package com.store.api.repository;

import com.store.api.model.PaymentFee;
import com.store.api.model.PaymentFeeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentFeeRepository extends JpaRepository<PaymentFee, PaymentFeeId> {
    PaymentFee findByMethodAndInstallments(String method, Integer installments);
}
