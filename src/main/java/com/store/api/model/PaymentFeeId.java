package com.store.api.model;

import java.io.Serializable;
import java.util.Objects;

public class PaymentFeeId implements Serializable {

    private String method;
    private Integer installments;

    public PaymentFeeId() {}

    public PaymentFeeId(String method, Integer installments) {
        this.method = method;
        this.installments = installments;
    }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Integer getInstallments() { return installments; }
    public void setInstallments(Integer installments) { this.installments = installments; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PaymentFeeId)) return false;
        PaymentFeeId that = (PaymentFeeId) o;
        return Objects.equals(method, that.method) && Objects.equals(installments, that.installments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(method, installments);
    }
}
