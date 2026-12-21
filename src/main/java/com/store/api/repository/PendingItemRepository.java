package com.store.api.repository;

import com.store.api.model.PendingItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PendingItemRepository extends JpaRepository<PendingItem, Long> {
}
