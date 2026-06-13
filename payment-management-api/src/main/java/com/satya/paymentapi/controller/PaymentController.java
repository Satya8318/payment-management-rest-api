package com.satya.paymentapi.controller;

import com.satya.paymentapi.dto.ApiResponse;
import com.satya.paymentapi.dto.PaymentRequest;
import com.satya.paymentapi.enums.PaymentMode;
import com.satya.paymentapi.enums.PaymentStatus;
import com.satya.paymentapi.model.Payment;
import com.satya.paymentapi.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Create a new payment
    @PostMapping
    public ResponseEntity<ApiResponse<Payment>> createPayment(@Valid @RequestBody PaymentRequest request) {
        Payment payment = paymentService.createPayment(request);
        return new ResponseEntity<>(ApiResponse.success("Payment created successfully", payment), HttpStatus.CREATED);
    }

    // Get all payments
    @GetMapping
    public ResponseEntity<ApiResponse<List<Payment>>> getAllPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        return ResponseEntity.ok(ApiResponse.success("Payments fetched successfully", payments));
    }

    // Get payment by id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Payment>> getPaymentById(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(ApiResponse.success("Payment fetched successfully", payment));
    }

    // Update payment
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Payment>> updatePayment(@PathVariable Long id,
                                                               @Valid @RequestBody PaymentRequest request) {
        Payment payment = paymentService.updatePayment(id, request);
        return ResponseEntity.ok(ApiResponse.success("Payment updated successfully", payment));
    }

    // Delete payment
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.ok(ApiResponse.success("Payment deleted successfully", null));
    }

    // Get payments by status
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Payment>>> getPaymentsByStatus(@PathVariable PaymentStatus status) {
        List<Payment> payments = paymentService.getPaymentsByStatus(status);
        return ResponseEntity.ok(ApiResponse.success("Payments fetched successfully", payments));
    }

    // Get payments by mode
    @GetMapping("/mode/{mode}")
    public ResponseEntity<ApiResponse<List<Payment>>> getPaymentsByMode(@PathVariable PaymentMode mode) {
        List<Payment> payments = paymentService.getPaymentsByMode(mode);
        return ResponseEntity.ok(ApiResponse.success("Payments fetched successfully", payments));
    }

    // Search payments by payer name
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Payment>>> searchByPayerName(@RequestParam String payerName) {
        List<Payment> payments = paymentService.searchByPayerName(payerName);
        return ResponseEntity.ok(ApiResponse.success("Payments fetched successfully", payments));
    }

    // Update payment status only
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Payment>> updateStatus(@PathVariable Long id,
                                                              @RequestParam PaymentStatus status) {
        Payment payment = paymentService.updateStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Payment status updated successfully", payment));
    }
}
