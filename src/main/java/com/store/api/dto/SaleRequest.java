package com.store.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public class SaleRequest {

    @NotBlank(message = "Payment method is required.")
    private String paymentMethod;

    @Min(value = 1, message = "Installments must be at least 1.")
    @Max(value = 12, message = "Installments cannot be more than 12.")
    private Integer installments;

    @NotEmpty(message = "Sale must have at least one item.")
    @Valid
    private List<Item> items;

    public static class Item {
        @NotBlank(message = "Product ID is required.")
        private String productId;

        @NotNull(message = "Quantity is required.")
        @Min(value = 1, message = "Quantity must be at least 1.")
        private Integer quantity;

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public Integer getInstallments() { return installments; }
    public void setInstallments(Integer installments) { this.installments = installments; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}
