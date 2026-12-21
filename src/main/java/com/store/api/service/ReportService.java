package com.store.api.service;

import com.store.api.dto.ReportResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private final JdbcTemplate jdbc;

    public ReportService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public ReportResponse getFullReport(String fromDate, int topLimit) {
        String where = (fromDate != null && !fromDate.isEmpty()) ? " WHERE date >= ?" : "";

        // 1. Resumo financeiro
        String sqlSummary = "SELECT COUNT(*) AS total_sales, " +
                "COALESCE(SUM(total), 0) AS gross, " +
                "COALESCE(SUM(fee_amount), 0) AS fees, " +
                "COALESCE(SUM(net_total), 0) AS net " +
                "FROM sales" + where;

        Map<String, Object> summary;
        if (fromDate != null && !fromDate.isEmpty()) {
            summary = jdbc.queryForMap(sqlSummary, fromDate);
        } else {
            summary = jdbc.queryForMap(sqlSummary);
        }

        int totalSales = ((Number) summary.get("total_sales")).intValue();
        double gross = ((Number) summary.get("gross")).doubleValue();
        double fees = ((Number) summary.get("fees")).doubleValue();
        double net = ((Number) summary.get("net")).doubleValue();

        // 2. Vendas por método de pagamento
        String sqlByPayment = "SELECT payment_method AS method, COUNT(*) AS qty, COALESCE(SUM(total), 0) AS total " +
                "FROM sales" + where + " GROUP BY payment_method ORDER BY total DESC";

        List<Map<String, Object>> byPayment = (fromDate != null && !fromDate.isEmpty())
                ? jdbc.queryForList(sqlByPayment, fromDate)
                : jdbc.queryForList(sqlByPayment);

        // 3. Top produtos
        String sqlTop = "SELECT p.name AS name, SUM(si.quantity) AS qty, COALESCE(SUM(si.quantity * si.price), 0) AS total " +
                "FROM sale_items si " +
                "JOIN products p ON si.product_id = p.id " +
                "JOIN sales s ON si.sale_id = s.id " +
                (fromDate != null && !fromDate.isEmpty() ? "WHERE s.date >= ? " : "") +
                "GROUP BY p.id ORDER BY qty DESC LIMIT ?";

        List<Map<String, Object>> topProducts;
        if (fromDate != null && !fromDate.isEmpty()) {
            topProducts = jdbc.queryForList(sqlTop, fromDate, topLimit);
        } else {
            topProducts = jdbc.queryForList(sqlTop, topLimit);
        }

        return new ReportResponse(totalSales, gross, fees, net, byPayment, topProducts);
    }
}
