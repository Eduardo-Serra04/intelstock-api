package com.store.api;

import com.store.api.model.PendingItem;
import com.store.api.repository.PendingItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/pending")
@CrossOrigin(origins = "*")
public class PendingItemController {

    private final PendingItemRepository pendingItemRepository;

    public PendingItemController(PendingItemRepository pendingItemRepository) {
        this.pendingItemRepository = pendingItemRepository;
    }

    // GET /api/pending — lista todos os itens pendentes
    @GetMapping
    public List<PendingItem> listAll() {
        return pendingItemRepository.findAll();
    }

    // POST /api/pending — registra um novo item pendente
    @PostMapping
    public PendingItem create(@RequestBody PendingItem body) {
        PendingItem item = new PendingItem();
        item.setProductId(body.getProductId());
        item.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return pendingItemRepository.save(item);
    }

    // DELETE /api/pending/{id} — remove/resolve um pendente pelo id da linha
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!pendingItemRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pendingItemRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
