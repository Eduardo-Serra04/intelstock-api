package com.store.api.service;

import com.store.api.dto.SaleRequest;
import com.store.api.dto.SaleResponse;
import com.store.api.model.*;
import com.store.api.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final SaleItemRepository saleItemRepository;
    private final ProductRepository productRepository;
    private final PaymentFeeRepository paymentFeeRepository;

    public SaleService(SaleRepository saleRepository,
                       SaleItemRepository saleItemRepository,
                       ProductRepository productRepository,
                       PaymentFeeRepository paymentFeeRepository) {
        this.saleRepository = saleRepository;
        this.saleItemRepository = saleItemRepository;
        this.productRepository = productRepository;
        this.paymentFeeRepository = paymentFeeRepository;
    }

    @Transactional
    public SaleResponse registerSale(SaleRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sale must have at least one item.");
        }
        if (request.getPaymentMethod() == null || request.getPaymentMethod().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Payment method is required.");
        }

        String method = request.getPaymentMethod();
        int installments = request.getInstallments() == null ? 1 : request.getInstallments();

        // 1. Buscar produtos e calcular total
        double total = 0.0;
        List<SaleItem> saleItems = new ArrayList<>();

        for (SaleRequest.Item item : request.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Product not found: " + item.getProductId()));

            if (product.getIsDeleted() != null && product.getIsDeleted() != 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Product is deleted: " + item.getProductId());
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Invalid quantity for product: " + item.getProductId());
            }
            if (product.getQuantity() < item.getQuantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Not enough stock for product: " + item.getProductId() +
                        " (available: " + product.getQuantity() + ")");
            }

            total += product.getPrice() * item.getQuantity();

            SaleItem si = new SaleItem();
            si.setProductId(product.getId());
            si.setQuantity(item.getQuantity());
            si.setPrice(product.getPrice());
            saleItems.add(si);
        }

        // 2. Buscar taxa da forma de pagamento
        PaymentFee fee = paymentFeeRepository.findByMethodAndInstallments(method, installments);
        double feePercent = (fee != null) ? fee.getFeePercent() : 0.0;
        double feeAmount = total * (feePercent / 100.0);
        double netTotal = total - feeAmount;

        // 3. Salvar Sale
        Sale sale = new Sale();
        sale.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        sale.setTotal(total);
        sale.setPaymentMethod(method);
        sale.setInstallments(installments);
        sale.setFeeAmount(feeAmount);
        sale.setNetTotal(netTotal);
        sale = saleRepository.save(sale);

        // 4. Salvar itens e baixar estoque
        for (SaleItem si : saleItems) {
            si.setSaleId(sale.getId());
            saleItemRepository.save(si);

            Product product = productRepository.findById(si.getProductId()).get();
            product.setQuantity(product.getQuantity() - si.getQuantity());
            productRepository.save(product);
        }

        return new SaleResponse(sale, saleItems);
    }
}
