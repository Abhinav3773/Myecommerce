package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.entity.OrderItem;
import com.app.PiyushClothCollection.repository.OrderRepository;

@Service
@Transactional
public class OrderServiceImpl implements OrderService{

	@Autowired
    private OrderRepository orderRepository;

    @Override
    public List<Order> getOrdersByUserId(String userId) throws IOException {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public Order getOrderByOrderId(String orderId) throws IOException {
        return orderRepository.findByOrderId(orderId).orElse(null);
    }

    @Override
    public Order placeOrder(Order order) throws IOException {
        // Validate required fields
        if (order == null || order.getUserId() == null || order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
            throw new IOException("Order, userId, and orderItems are required.");
        }
        // Set orderId if not set
        if (order.getOrderId() == null || order.getOrderId().isEmpty()) {
            order.setOrderId("ORD" + System.currentTimeMillis());
        }
        // Set createdAt and orderDate
        order.setCreatedAt(Instant.now().toString());
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now().toString());
        }
        // Calculate totals if not set
        if (order.getSubtotal() == null || order.getSubtotal().compareTo(BigDecimal.ZERO) == 0) {
            BigDecimal subtotal = BigDecimal.ZERO;
            for (OrderItem item : order.getOrderItems()) {
                subtotal = subtotal.add(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            }
            order.setSubtotal(subtotal);
        }
        if (order.getDiscountAmount() == null) order.setDiscountAmount(BigDecimal.ZERO);
        if (order.getTaxAmount() == null) order.setTaxAmount(BigDecimal.ZERO);
        if (order.getShippingCharge() == null) order.setShippingCharge(BigDecimal.ZERO);
        if (order.getTotalAmount() == null || order.getTotalAmount().compareTo(BigDecimal.ZERO) == 0) {
            BigDecimal total = order.getSubtotal()
                    .subtract(order.getDiscountAmount())
                    .add(order.getTaxAmount())
                    .add(order.getShippingCharge());
            order.setTotalAmount(total);
        }
        // Set createdAt for order items
        for (OrderItem item : order.getOrderItems()) {
            if (item.getCreatedAt() == null) {
                item.setCreatedAt(Instant.now().toString());
            }
            item.setOrderId(order.getOrderId());
        }
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrderStatus(String orderId, String status) throws IOException {
        Optional<Order> opt = orderRepository.findByOrderId(orderId);
        if (opt.isEmpty()) return null;
        Order order = opt.get();
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public Order updatePaymentStatus(String orderId, String paymentStatus) throws IOException{
        Optional<Order> opt = orderRepository.findByOrderId(orderId);
        if (opt.isEmpty()) return null;
        Order order = opt.get();
        order.setPaymentStatus(paymentStatus);
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(String orderId, Order updatedOrder) throws IOException{
        Optional<Order> opt = orderRepository.findByOrderId(orderId);
        if (opt.isEmpty()) return null;
        Order order = opt.get();
        // Only update allowed fields
        order.setAddressId(updatedOrder.getAddressId());
        order.setOrderDate(updatedOrder.getOrderDate());
        order.setStatus(updatedOrder.getStatus());
        order.setSubtotal(updatedOrder.getSubtotal());
        order.setDiscountAmount(updatedOrder.getDiscountAmount());
        order.setTaxAmount(updatedOrder.getTaxAmount());
        order.setShippingCharge(updatedOrder.getShippingCharge());
        order.setTotalAmount(updatedOrder.getTotalAmount());
        order.setPaymentMethod(updatedOrder.getPaymentMethod());
        order.setPaymentStatus(updatedOrder.getPaymentStatus());
        order.setOrderItems(updatedOrder.getOrderItems());
        // Do not update orderId, userId, createdAt
        return orderRepository.save(order);
    }

    @Override
    public boolean deleteOrder(String orderId) throws IOException{
        Optional<Order> opt = orderRepository.findByOrderId(orderId);
        if (opt.isEmpty()) return false;
        orderRepository.delete(opt.get());
        return true;
    }

    @Override
    public List<Order> getAllOrders() throws IOException{
        return orderRepository.findAll();
    }
}
