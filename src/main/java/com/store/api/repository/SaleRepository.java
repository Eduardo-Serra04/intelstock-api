package com.store.api.repository;

import com.store.api.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByDateGreaterThanEqualOrderByDateDesc(String fromDate);
    List<Sale> findAllByOrderByDateDesc();
}
