package com.satya.paymentapi.service;

import com.satya.paymentapi.dto.PaymentRequest;
import com.satya.paymentapi.enums.PaymentMode;
import com.satya.paymentapi.enums.PaymentStatus;
import com.satya.paymentapi.exception.ResourceNotFoundException;
import com.satya.paymentapi.model.Payment;
import com.satya.paymentapi.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment createPayment(PaymentRequest request) {
        Payment payment = new Payment();
        mapRequestToEntity(request, payment);
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
    }

    public Payment updatePayment(Long id, PaymentRequest request) {
        Payment payment = getPaymentById(id);
        mapRequestToEntity(request, payment);
        return paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        Payment payment = getPaymentById(id);
        paymentRepository.delete(payment);
    }

    public List<Payment> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status);
    }

    public List<Payment> getPaymentsByMode(PaymentMode mode) {
        return paymentRepository.findByPaymentMode(mode);
    }

    public List<Payment> searchByPayerName(String payerName) {
        return paymentRepository.findByPayerNameContainingIgnoreCase(payerName);
    }

    public Payment updateStatus(Long id, PaymentStatus status) {
        Payment payment = getPaymentById(id);
        payment.setStatus(status);
        return paymentRepository.save(payment);
    }

    private void mapRequestToEntity(PaymentRequest request, Payment payment) {
        payment.setPayerName(request.getPayerName());
        payment.setPayeeName(request.getPayeeName());
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode());
        payment.setReferenceNumber(request.getReferenceNumber());
        if (request.getStatus() != null) {
            payment.setStatus(request.getStatus());
        } else if (payment.getStatus() == null) {
            payment.setStatus(PaymentStatus.PENDING);
        }
    }
}
