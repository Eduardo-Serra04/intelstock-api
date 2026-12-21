package com.store.api.repository;

import com.store.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findByIsDeleted(Integer isDeleted);

    List<Product> findByCategoryId(String categoryId);
}
