package com.store.api;

import com.store.api.model.PaymentFee;
import com.store.api.model.PaymentFeeId;
import com.store.api.repository.PaymentFeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin(origins = "*")
public class PaymentFeeController {

    private final PaymentFeeRepository paymentFeeRepository;

    public PaymentFeeController(PaymentFeeRepository paymentFeeRepository) {
        this.paymentFeeRepository = paymentFeeRepository;
    }

    // GET /api/fees — lista todas as taxas
    @GetMapping
    public List<PaymentFee> listAll() {
        return paymentFeeRepository.findAll();
    }

    // GET /api/fees/{method}/{installments} — busca uma taxa específica
    @GetMapping("/{method}/{installments}")
    public ResponseEntity<PaymentFee> getFee(@PathVariable String method,
                                             @PathVariable Integer installments) {
        PaymentFee fee = paymentFeeRepository.findByMethodAndInstallments(method, installments);
        if (fee == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(fee);
    }

    // PUT /api/fees/{method}/{installments} — cria ou atualiza a taxa
    @PutMapping("/{method}/{installments}")
    public PaymentFee upsertFee(@PathVariable String method,
                                @PathVariable Integer installments,
                                @RequestBody PaymentFee body) {
        PaymentFeeId id = new PaymentFeeId(method, installments);
        PaymentFee fee = paymentFeeRepository.findById(id).orElse(new PaymentFee(method, installments, 0.0));
        fee.setFeePercent(body.getFeePercent());
        return paymentFeeRepository.save(fee);
    }

    // DELETE /api/fees/{method}/{installments} — remove uma taxa
    @DeleteMapping("/{method}/{installments}")
    public ResponseEntity<Void> deleteFee(@PathVariable String method,
                                          @PathVariable Integer installments) {
        PaymentFee fee = paymentFeeRepository.findByMethodAndInstallments(method, installments);
        if (fee == null) return ResponseEntity.notFound().build();
        paymentFeeRepository.delete(fee);
        return ResponseEntity.noContent().build();
    }
}
