package com.store.api;

import com.store.api.model.Category;
import com.store.api.model.Product;
import com.store.api.repository.CategoryRepository;
import com.store.api.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryController(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    // GET /api/categories — lista todas as categorias
    @GetMapping
    public List<Category> listAll() {
        return categoryRepository.findAll();
    }

    // GET /api/categories/{id} — busca categoria pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable String id) {
        return categoryRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/categories/tree — retorna a árvore de categorias (formato aninhado)
    @GetMapping("/tree")
    public List<Map<String, Object>> getTree() {
        List<Category> all = categoryRepository.findAll();
        List<Category> roots = new ArrayList<>();
        for (Category c : all) {
            if (c.getParentId() == null || c.getParentId().isEmpty()) {
                roots.add(c);
            }
        }
        List<Map<String, Object>> tree = new ArrayList<>();
        for (Category root : roots) {
            tree.add(buildNode(root, all));
        }
        return tree;
    }

    private Map<String, Object> buildNode(Category node, List<Category> all) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", node.getId());
        map.put("name", node.getName());
        map.put("parentId", node.getParentId());

        List<Map<String, Object>> children = new ArrayList<>();
        for (Category c : all) {
            if (node.getId().equals(c.getParentId())) {
                children.add(buildNode(c, all));
            }
        }
        map.put("children", children);
        return map;
    }

    // POST /api/categories — cria uma categoria
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Category category) {
        if (category.getParentId() != null && category.getParentId().isEmpty()) {
            category.setParentId(null);
        }
        if (category.getParentId() != null && !categoryRepository.existsById(category.getParentId())) {
            return ResponseEntity.badRequest().body("Parent category not found.");
        }
        return ResponseEntity.ok(categoryRepository.save(category));
    }

    // PUT /api/categories/{id} — atualiza nome e/ou parent
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody Category updated) {
        Optional<Category> existing = categoryRepository.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();

        Category cat = existing.get();

        if (updated.getName() != null && !updated.getName().isEmpty()) {
            cat.setName(updated.getName());
        }

        if (updated.getParentId() != null) {
            String newParent = updated.getParentId().isEmpty() ? null : updated.getParentId();

            if (newParent != null) {
                // 1) Não pode ser pai de si mesmo
                if (newParent.equals(id)) {
                    return ResponseEntity.badRequest().body("Cannot move category under itself.");
                }
                // 2) Pai tem que existir
                if (!categoryRepository.existsById(newParent)) {
                    return ResponseEntity.badRequest().body("Parent category not found.");
                }
                // 3) Não pode mover para uma descendente (evita ciclo)
                List<Category> all = categoryRepository.findAll();
                List<String> descendants = getDescendantIds(id, all);
                if (descendants.contains(newParent)) {
                    return ResponseEntity.badRequest().body("Cannot move category under its own descendant.");
                }
            }

            cat.setParentId(newParent);
        }

        return ResponseEntity.ok(categoryRepository.save(cat));
    }

    // DELETE /api/categories/{id} — deleta categoria (bloqueia se tiver filhos ou produtos)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!categoryRepository.existsById(id)) return ResponseEntity.notFound().build();

        List<Category> children = categoryRepository.findByParentId(id);
        if (!children.isEmpty()) {
            return ResponseEntity.badRequest().body("Cannot delete: this category has subcategories.");
        }

        List<Product> products = productRepository.findByCategoryId(id);
        if (!products.isEmpty()) {
            return ResponseEntity.badRequest().body("Cannot delete: this category has products.");
        }

        categoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Helper: pega todos os descendentes de uma categoria (IDs)
    private List<String> getDescendantIds(String rootId, List<Category> all) {
        List<String> ids = new ArrayList<>();
        ids.add(rootId);
        for (Category c : all) {
            if (rootId.equals(c.getParentId())) {
                ids.addAll(getDescendantIds(c.getId(), all));
            }
        }
        return ids;
    }
}
