package com.store.api;

import com.store.api.dto.ResolvePendingRequest;
import com.store.api.model.PendingItem;
import com.store.api.model.Product;
import com.store.api.repository.PendingItemRepository;
import com.store.api.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/pending")
@CrossOrigin(origins = "*")
public class PendingItemController {

    private final PendingItemRepository pendingItemRepository;
    private final ProductRepository productRepository;

    public PendingItemController(PendingItemRepository pendingItemRepository,
                                 ProductRepository productRepository) {
        this.pendingItemRepository = pendingItemRepository;
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<PendingItem> listAll() {
        return pendingItemRepository.findAll();
    }

    @PostMapping
    public PendingItem create(@RequestBody PendingItem body) {
        PendingItem item = new PendingItem();
        item.setProductId(body.getProductId());
        item.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return pendingItemRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!pendingItemRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pendingItemRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // POST /api/pending/{id}/resolve — cria o produto e remove o pendente numa transação
    @PostMapping("/{id}/resolve")
    @Transactional
    public Product resolvePending(@PathVariable Long id, @RequestBody ResolvePendingRequest body) {
        PendingItem pending = pendingItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pending item not found."));

        if (body.getId() == null || body.getId().isEmpty()) {
            body.setId(pending.getProductId());
        }

        Product product = new Product();
        product.setId(body.getId());
        product.setName(body.getName());
        product.setCategoryId(body.getCategoryId());
        product.setQuantity(body.getQuantity());
        product.setPrice(body.getPrice());
        product.setIsDeleted(0);

        Product saved = productRepository.save(product);
        pendingItemRepository.delete(pending);
        return saved;
    }
}
