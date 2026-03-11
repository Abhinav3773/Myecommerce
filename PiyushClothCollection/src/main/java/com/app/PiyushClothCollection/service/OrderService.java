package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.OrderDTO;
import com.app.PiyushClothCollection.entity.Order;
import org.springframework.web.bind.annotation.PathVariable;

public interface OrderService {
	
	public List<Order> getOrdersByUserId(String userId) throws IOException;
	
	public Order getOrderByOrderId(String orderId) throws IOException;
	
	public Order placeOrder(OrderDTO orderDTO) throws IOException;
	
	public Order updateOrderStatus(String orderId, String status) throws IOException;
	
	public Order updatePaymentStatus(String orderId, String paymentStatus) throws IOException;
	
	public Order updateOrder(String orderId, OrderDTO orderDTO) throws IOException;
	
	public boolean deleteOrder(String orderId) throws IOException;
	
	public List<OrderDTO> getAllOrders() throws IOException;

	public List<OrderDTO> getAllOrdersByUserId(String userId) throws IOException;
}
