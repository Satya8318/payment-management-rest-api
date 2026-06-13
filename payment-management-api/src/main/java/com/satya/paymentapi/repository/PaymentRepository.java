package com.satya.paymentapi.repository;

import com.satya.paymentapi.enums.PaymentMode;
import com.satya.paymentapi.enums.PaymentStatus;
import com.satya.paymentapi.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByStatus(PaymentStatus status);

    List<Payment> findByPaymentMode(PaymentMode paymentMode);

    List<Payment> findByPayerNameContainingIgnoreCase(String payerName);
}
