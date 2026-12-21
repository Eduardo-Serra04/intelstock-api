package com.store.api;

import com.store.api.dto.SaleRequest;
import com.store.api.dto.SaleResponse;
import com.store.api.model.Sale;
import com.store.api.model.SaleItem;
import com.store.api.repository.SaleItemRepository;
import com.store.api.repository.SaleRepository;
import com.store.api.service.SaleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*")
public class SaleController {

    private final SaleService saleService;
    private final SaleRepository saleRepository;
    private final SaleItemRepository saleItemRepository;

    public SaleController(SaleService saleService,
                          SaleRepository saleRepository,
                          SaleItemRepository saleItemRepository) {
        this.saleService = saleService;
        this.saleRepository = saleRepository;
        this.saleItemRepository = saleItemRepository;
    }

    // POST /api/sales — registra uma venda
    @PostMapping
    public ResponseEntity<SaleResponse> registerSale(@RequestBody SaleRequest request) {
        return ResponseEntity.ok(saleService.registerSale(request));
    }

    // GET /api/sales — lista todas as vendas
    @GetMapping
    public List<Sale> listAll() {
        return saleRepository.findAll();
    }

    // GET /api/sales/{id} — detalhe da venda + itens
    @GetMapping("/{id}")
    public ResponseEntity<SaleResponse> getById(@PathVariable Long id) {
        Optional<Sale> sale = saleRepository.findById(id);
        if (sale.isEmpty()) return ResponseEntity.notFound().build();
        List<SaleItem> items = saleItemRepository.findBySaleId(id);
        return ResponseEntity.ok(new SaleResponse(sale.get(), items));
    }
}
