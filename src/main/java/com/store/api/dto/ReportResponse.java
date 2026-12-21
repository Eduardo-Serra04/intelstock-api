package com.store.api.dto;

import java.util.List;
import java.util.Map;

public class ReportResponse {

    private int totalSales;
    private double grossRevenue;
    private double totalFees;
    private double netRevenue;
    private List<Map<String, Object>> salesByPayment;
    private List<Map<String, Object>> topProducts;

    public ReportResponse() {}

    public ReportResponse(int totalSales, double grossRevenue, double totalFees, double netRevenue,
                          List<Map<String, Object>> salesByPayment,
                          List<Map<String, Object>> topProducts) {
        this.totalSales = totalSales;
        this.grossRevenue = grossRevenue;
        this.totalFees = totalFees;
        this.netRevenue = netRevenue;
        this.salesByPayment = salesByPayment;
        this.topProducts = topProducts;
    }

    // getters e setters
    public int getTotalSales() { return totalSales; }
    public void setTotalSales(int totalSales) { this.totalSales = totalSales; }

    public double getGrossRevenue() { return grossRevenue; }
    public void setGrossRevenue(double grossRevenue) { this.grossRevenue = grossRevenue; }

    public double getTotalFees() { return totalFees; }
    public void setTotalFees(double totalFees) { this.totalFees = totalFees; }

    public double getNetRevenue() { return netRevenue; }
    public void setNetRevenue(double netRevenue) { this.netRevenue = netRevenue; }

    public List<Map<String, Object>> getSalesByPayment() { return salesByPayment; }
    public void setSalesByPayment(List<Map<String, Object>> salesByPayment) { this.salesByPayment = salesByPayment; }

    public List<Map<String, Object>> getTopProducts() { return topProducts; }
    public void setTopProducts(List<Map<String, Object>> topProducts) { this.topProducts = topProducts; }
}
