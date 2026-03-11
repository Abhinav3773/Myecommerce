package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.PiyushClothCollection.entity.User;
import com.app.PiyushClothCollection.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.OrderDTO;
import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.entity.OrderItem;
import com.app.PiyushClothCollection.repository.OrderRepository;

@Service
@Transactional
public class OrderServiceImpl implements OrderService{

	@Autowired
    private OrderRepository orderRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Order> getOrdersByUserId(String userId) throws IOException {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public Order getOrderByOrderId(String orderId) throws IOException {
        return orderRepository.findByOrderId(orderId).orElse(null);
    }

    @Override
    public Order placeOrder(OrderDTO orderDTO) throws IOException {
        // Validate required fields    	
    	
        if (orderDTO == null || orderDTO.getUserId() == null || orderDTO.getOrderItems() == null || orderDTO.getOrderItems().isEmpty()) {
            throw new IOException("Order, userId, and orderItems are required.");
        }
        // Set orderId if not set
        if (orderDTO.getOrderId() == null || orderDTO.getOrderId().isEmpty()) {
        	orderDTO.setOrderId("ORD" + System.currentTimeMillis());
        }
        // Set createdAt and orderDate
        orderDTO.setCreatedAt(Instant.now().toString());
        if (orderDTO.getOrderDate() == null) {
        	orderDTO.setOrderDate(LocalDateTime.now().toString());
        }
        // Calculate totals if not set
        if (orderDTO.getSubtotal() == null || orderDTO.getSubtotal().compareTo(BigDecimal.ZERO) == 0) {
            BigDecimal subtotal = BigDecimal.ZERO;
            for (OrderItem item : orderDTO.getOrderItems()) {
                subtotal = subtotal.add(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            }
            orderDTO.setSubtotal(subtotal);
        }
        if (orderDTO.getDiscountAmount() == null) orderDTO.setDiscountAmount(BigDecimal.ZERO);
        if (orderDTO.getTaxAmount() == null) orderDTO.setTaxAmount(BigDecimal.ZERO);
        if (orderDTO.getShippingCharge() == null) orderDTO.setShippingCharge(BigDecimal.ZERO);
        if (orderDTO.getTotalAmount() == null || orderDTO.getTotalAmount().compareTo(BigDecimal.ZERO) == 0) {
            BigDecimal total = orderDTO.getSubtotal()
                    .subtract(orderDTO.getDiscountAmount())
                    .add(orderDTO.getTaxAmount())
                    .add(orderDTO.getShippingCharge());
            orderDTO.setTotalAmount(total);
        }
        // Set createdAt for order items
        for (OrderItem item : orderDTO.getOrderItems()) {
            if (item.getCreatedAt() == null) {
                item.setCreatedAt(Instant.now().toString());
            }
            item.setOrderId(orderDTO.getOrderId());
        }
        Order order = new Order();
        order = OrderDTO.toEntity(orderDTO);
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
    public Order updateOrder(String orderId, OrderDTO orderDTO) throws IOException{
        Order order = orderRepository.findByOrderId(orderId).orElseThrow(() -> new IOException("Order Not Found.."));
        
        order.setAddressId(orderDTO.getAddressId());
        order.setOrderDate(orderDTO.getOrderDate());
        order.setStatus(orderDTO.getStatus());
        order.setSubtotal(orderDTO.getSubtotal());
        order.setDiscountAmount(orderDTO.getDiscountAmount());
        order.setTaxAmount(orderDTO.getTaxAmount());
        order.setShippingCharge(orderDTO.getShippingCharge());
        order.setTotalAmount(orderDTO.getTotalAmount());
        order.setPaymentMethod(orderDTO.getPaymentMethod());
        order.setPaymentStatus(orderDTO.getPaymentStatus());
        order.setOrderItems(orderDTO.getOrderItems());
        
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
    public List<OrderDTO> getAllOrders() throws IOException{
        Iterable<Order> orders = orderRepository.findAll();
        List<OrderDTO> listOrderDTO = new ArrayList<>();

        orders.forEach( order -> {
            User userName = userRepository.findByUserId(order.getUserId()).orElse(null);
            if(userName == null){
                try {
                    throw new IOException("User not found for order: " + order.getOrderId());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            OrderDTO orderDTO = OrderDTO.fromEntity(order);
            orderDTO.setUserId(userName.getName());
            listOrderDTO.add(orderDTO);
        });
        return listOrderDTO;
    }

    @Override
    public List<OrderDTO> getAllOrdersByUserId(String userId) throws IOException {
        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDTO> listOrderDTO = new ArrayList<>();
        orders.forEach(order -> {
            OrderDTO orderDTO = OrderDTO.fromEntity(order);
            listOrderDTO.add(orderDTO);
        });
        return listOrderDTO;
    }
}
