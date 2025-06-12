package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderAPI {

    @Autowired
    private OrderService orderService;

    // Get all orders for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable String userId) throws IOException{
        List<Order> orders = orderService.getOrdersByUserId(userId);
        if (orders == null || orders.isEmpty()) {
            throw new IOException("Orders are empty..");
        }
        return ResponseEntity.ok(orders);
    }

    // Get order by orderId
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable String orderId) throws IOException{
        Order order = orderService.getOrderByOrderId(orderId);
        if (order == null) {
        	throw new IOException("Orders are empty..");
        }
        return ResponseEntity.ok(order);
    }

    // Place a new order
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) throws IOException{
        // Validate required fields
        if (order == null || order.getUserId() == null || order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
            throw new IOException("Order, userId, and orderItems are required.");
        }
        try {
            Order placedOrder = orderService.placeOrder(order);
            return ResponseEntity.ok(placedOrder);
        } catch (Exception e) {
        	throw new IOException(e);
        }
    }

    // Update order status
    @PutMapping("/{orderId}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable String orderId, @RequestParam String status) throws IOException{
        if (status == null || status.isEmpty()) {
            throw new IOException("Status is required.");
        }
        Order updated = orderService.updateOrderStatus(orderId, status);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Update payment status
    @PutMapping("/{orderId}/payment-status")
    public ResponseEntity<Order> updatePaymentStatus(@PathVariable String orderId, @RequestParam String paymentStatus) throws IOException{
        if (paymentStatus == null || paymentStatus.isEmpty()) {
            throw new IOException("Payment status is required.");
        }
        Order updated = orderService.updatePaymentStatus(orderId, paymentStatus);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Update order details (except orderId, userId, createdAt)
    @PutMapping("/{orderId}")
    public ResponseEntity<?> updateOrder(@PathVariable String orderId, @RequestBody Order order) throws IOException{
        if (order == null) {
            throw new IOException("Order data is required.");
        }
        Order updated = orderService.updateOrder(orderId, order);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Delete an order
    @DeleteMapping("/{orderId}")
    public ResponseEntity<?> deleteOrder(@PathVariable String orderId) throws IOException{
        boolean deleted = orderService.deleteOrder(orderId);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // Get all orders (admin use)
    @GetMapping("/all")
    public ResponseEntity<List<Order>> getAllOrders() throws IOException{
        List<Order> orders = orderService.getAllOrders();
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(orders);
    }
}
