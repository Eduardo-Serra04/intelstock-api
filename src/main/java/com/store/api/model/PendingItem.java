package com.store.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pending_items")
public class PendingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private String productId;

    @Column(name = "date", nullable = false)
    private String date;

    public PendingItem() {}

    public PendingItem(String productId, String date) {
        this.productId = productId;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
