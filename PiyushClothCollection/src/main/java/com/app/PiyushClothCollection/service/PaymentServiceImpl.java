package com.app.PiyushClothCollection.service;

import com.app.PiyushClothCollection.dto.PaymentDTO;
import com.app.PiyushClothCollection.entity.Payment;
import com.app.PiyushClothCollection.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService{

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    private PaymentDTO toDTO(Payment payment) {
        // Implement your mapping logic or use ModelMapper
        return PaymentDTO.fromEntity(payment);
    }

    private Payment toEntity(PaymentDTO dto) {
        // Implement your mapping logic or use ModelMapper
        return PaymentDTO.toEntity(dto);
    }

    @Override
    public List<PaymentDTO> getAllPayments() throws IOException {
        return paymentRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PaymentDTO getPaymentByPaymentId(String paymentId) throws IOException {
        Optional<Payment> payment = paymentRepository.findByPaymentId(paymentId);
        return payment.map(this::toDTO).orElse(null);
    }

    @Override
    public PaymentDTO getPaymentById(String id) throws IOException {
        Optional<Payment> payment = paymentRepository.findById(id);
        return payment.map(this::toDTO).orElse(null);
    }

    @Override
    public PaymentDTO createPayment(PaymentDTO paymentDTO) throws IOException {
        // Uniqueness check for paymentId
        if (paymentRepository.findByPaymentId(paymentDTO.getPaymentId()).isPresent()) {
            throw new IOException("Payment with this paymentId already exists");
        }
        Payment payment = toEntity(paymentDTO);
        return toDTO(paymentRepository.save(payment));
    }

    @Override
    public PaymentDTO updatePayment(String paymentId, PaymentDTO paymentDTO) throws IOException {
        Optional<Payment> existing = paymentRepository.findByPaymentId(paymentId);
        if (existing.isEmpty()) return null;
        Payment payment = toEntity(paymentDTO);
        payment.setId(existing.get().getId());
        payment.setPaymentId(paymentId);
        return toDTO(paymentRepository.save(payment));
    }

    @Override
    public boolean deletePayment(String paymentId) throws IOException {
        Optional<Payment> existing = paymentRepository.findByPaymentId(paymentId);
        if (existing.isEmpty()) return false;
        paymentRepository.delete(existing.get());
        return true;
    }

    @Override
    public List<PaymentDTO> searchPayments(String userId, String orderId, String status, String transactionId) throws IOException {
        Query query = new Query();

        if (userId != null && !userId.isEmpty()) {
            query.addCriteria(Criteria.where("userId").is(userId));
        }
        if (orderId != null && !orderId.isEmpty()) {
            query.addCriteria(Criteria.where("orderId").is(orderId));
        }
        if (status != null && !status.isEmpty()) {
            query.addCriteria(Criteria.where("status").is(status));
        }
        if (transactionId != null && !transactionId.isEmpty()) {
            query.addCriteria(Criteria.where("transactionId").is(transactionId));
        }

        List<Payment> payments = mongoTemplate.find(query, Payment.class);
        return payments.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PaymentDTO updatePaymentStatus(String paymentId, String status) throws IOException {
        Optional<Payment> existing = paymentRepository.findByPaymentId(paymentId);
        if (existing.isEmpty()) return null;
        Payment payment = existing.get();
        payment.setStatus(status);
        return toDTO(paymentRepository.save(payment));
    }

    @Override
    public List<PaymentDTO> getPaymentsByUserId(String userId) throws IOException {
        return paymentRepository.findByUserId(userId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PaymentDTO> getPaymentsByOrderId(String orderId) throws IOException {
        return paymentRepository.findByOrderId(orderId).stream().map(this::toDTO).collect(Collectors.toList());
    }
}
