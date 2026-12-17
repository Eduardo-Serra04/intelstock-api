package com.store.api;

import com.store.api.model.Product;
import com.store.api.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/ping")
    public String ping() {
        return "IntelStock API is running!";
    }

    // GET /api/products — lista produtos ativos
    @GetMapping
    public List<Product> listActiveProducts() {
        return productRepository.findByIsDeleted(0);
    }

    // GET /api/products/{id} — busca um produto pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable String id) {
        Optional<Product> product = productRepository.findById(id);
        return product.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/products — cria um produto
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        product.setIsDeleted(0);
        return productRepository.save(product);
    }

    // PUT /api/products/{id} — atualiza um produto
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id, @RequestBody Product updated) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Product product = existing.get();
        product.setName(updated.getName());
        product.setCategoryId(updated.getCategoryId());
        product.setQuantity(updated.getQuantity());
        product.setPrice(updated.getPrice());
        return ResponseEntity.ok(productRepository.save(product));
    }

    // DELETE /api/products/{id} — soft delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Product product = existing.get();
        product.setIsDeleted(1);
        productRepository.save(product);
        return ResponseEntity.noContent().build();
    }
}
