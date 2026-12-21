package com.store.api.dto;

import com.store.api.model.Sale;
import com.store.api.model.SaleItem;

import java.util.List;

public class SaleResponse {

    private Sale sale;
    private List<SaleItem> items;

    public SaleResponse() {}

    public SaleResponse(Sale sale, List<SaleItem> items) {
        this.sale = sale;
        this.items = items;
    }

    public Sale getSale() { return sale; }
    public void setSale(Sale sale) { this.sale = sale; }

    public List<SaleItem> getItems() { return items; }
    public void setItems(List<SaleItem> items) { this.items = items; }
}
