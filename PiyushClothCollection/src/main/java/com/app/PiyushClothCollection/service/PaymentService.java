package com.app.PiyushClothCollection.service;

import com.app.PiyushClothCollection.dto.PaymentDTO;

import java.io.IOException;
import java.util.List;

public interface PaymentService {

    public List<PaymentDTO> getAllPayments() throws IOException;

    public PaymentDTO getPaymentByPaymentId(String paymentId) throws IOException;

    public PaymentDTO getPaymentById(String id) throws IOException;

    public PaymentDTO createPayment(PaymentDTO paymentDTO) throws IOException;

    public PaymentDTO updatePayment(String paymentId, PaymentDTO paymentDTO) throws IOException;

    public boolean deletePayment(String paymentId) throws IOException;

    public List<PaymentDTO> searchPayments(String userId, String orderId, String status, String transactionId) throws IOException;

    public PaymentDTO updatePaymentStatus(String paymentId, String status) throws IOException;

    public List<PaymentDTO> getPaymentsByUserId(String userId) throws IOException;

    public List<PaymentDTO> getPaymentsByOrderId(String orderId) throws IOException;

}
