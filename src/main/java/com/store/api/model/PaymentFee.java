package com.store.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "payment_fees")
@IdClass(PaymentFeeId.class)
public class PaymentFee {

    @Id
    @Column(name = "method")
    private String method;

    @Id
    @Column(name = "installments")
    private Integer installments;

    @Column(name = "fee_percent", nullable = false)
    private Double feePercent;

    public PaymentFee() {}

    public PaymentFee(String method, Integer installments, Double feePercent) {
        this.method = method;
        this.installments = installments;
        this.feePercent = feePercent;
    }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Integer getInstallments() { return installments; }
    public void setInstallments(Integer installments) { this.installments = installments; }

    public Double getFeePercent() { return feePercent; }
    public void setFeePercent(Double feePercent) { this.feePercent = feePercent; }
}
