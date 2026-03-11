package com.app.PiyushClothCollection.api;

import com.app.PiyushClothCollection.dto.PaymentDTO;
import com.app.PiyushClothCollection.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/payment")
public class PaymentAPI {

    @Autowired
    private PaymentService paymentService;

    // Get all payments
    @GetMapping("/all")
    public ResponseEntity<List<PaymentDTO>> getAllPayments() throws IOException {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    // Get payment by paymentId
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentDTO> getPaymentByPaymentId(@PathVariable String paymentId) throws IOException {
        PaymentDTO payment = paymentService.getPaymentByPaymentId(paymentId);
        if (payment == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(payment);
    }

    // Get payment by database id
    @GetMapping("/by-id/{id}")
    public ResponseEntity<PaymentDTO> getPaymentById(@PathVariable String id) throws IOException {
        PaymentDTO payment = paymentService.getPaymentById(id);
        if (payment == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(payment);
    }

    // Create a new payment
    @PostMapping("/add")
    public ResponseEntity<PaymentDTO> createPayment(@RequestBody PaymentDTO paymentDTO) throws IOException {
        PaymentDTO created = paymentService.createPayment(paymentDTO);
        return ResponseEntity.ok(created);
    }

    // Update payment by paymentId
    @PutMapping("/{paymentId}")
    public ResponseEntity<PaymentDTO> updatePayment(@PathVariable String paymentId, @RequestBody PaymentDTO paymentDTO) throws IOException {
        PaymentDTO updated = paymentService.updatePayment(paymentId, paymentDTO);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    // Delete payment by paymentId
    @DeleteMapping("/{paymentId}")
    public ResponseEntity<Void> deletePayment(@PathVariable String paymentId) throws IOException {
        boolean deleted = paymentService.deletePayment(paymentId);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    // Search payments by userId, orderId, status, or transactionId
    @GetMapping("/search")
    public ResponseEntity<List<PaymentDTO>> searchPayments(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String orderId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String transactionId
    ) throws IOException {
        return ResponseEntity.ok(paymentService.searchPayments(userId, orderId, status, transactionId));
    }

    // Update payment status (e.g., after gateway callback)
    @PutMapping("/update-payment-status/{paymentId}")
    public ResponseEntity<PaymentDTO> updatePaymentStatus(
            @PathVariable String paymentId,
            @RequestParam String status
    ) throws IOException {
        PaymentDTO updated = paymentService.updatePaymentStatus(paymentId, status);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    // Get all payments for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PaymentDTO>> getPaymentsByUser(@PathVariable String userId) throws IOException {
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId));
    }

    // Get all payments for an order
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PaymentDTO>> getPaymentsByOrder(@PathVariable String orderId) throws IOException {
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId));
    }
}
