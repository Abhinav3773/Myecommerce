package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.entity.Order;

public interface OrderService {
	
	public List<Order> getOrdersByUserId(String userId) throws IOException;
	
	public Order getOrderByOrderId(String orderId) throws IOException;
	
	public Order placeOrder(Order order) throws IOException;
	
	public Order updateOrderStatus(String orderId, String status) throws IOException;
	
	public Order updatePaymentStatus(String orderId, String paymentStatus) throws IOException;
	
	public Order updateOrder(String orderId, Order updatedOrder) throws IOException;
	
	public boolean deleteOrder(String orderId) throws IOException;
	
	public List<Order> getAllOrders() throws IOException;

}
