package com.app.PiyushClothCollection.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.app.PiyushClothCollection.entity.Order;
import com.app.PiyushClothCollection.entity.OrderItem;

public class OrderDTO {
	
	private String id;
    
    private String orderId;

    private String userId;

    private String addressId;

    private String orderDate;

    private String status;

    private BigDecimal subtotal;

    private BigDecimal discountAmount; 

    private BigDecimal taxAmount; 

    private BigDecimal shippingCharge; 

    private BigDecimal totalAmount;

    private String paymentMethod;

    private String paymentStatus;

    private String createdAt;

    private List<OrderItem> orderItems;

    public enum Status {
        PENDING,
        PAID,
        PACKED,
        SHIPPED,
        DELIVERED,
        CANCELLED,
        REFUNDED
    }

    public enum PaymentMethod {
        COD,
        UPI,
        NETBANKING,
        CARD
    }

    public enum PaymentStatus {
        PENDING,
        COMPLETED,
        FAILED,
        REFUNDED
    }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
		this.addressId = addressId;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}

	public BigDecimal getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(BigDecimal taxAmount) {
		this.taxAmount = taxAmount;
	}

	public BigDecimal getShippingCharge() {
		return shippingCharge;
	}

	public void setShippingCharge(BigDecimal shippingCharge) {
		this.shippingCharge = shippingCharge;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public List<OrderItem> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}
    
	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	

	public static OrderDTO fromEntity(Order order) {
		OrderDTO orderDTO = new OrderDTO();
		orderDTO.setOrderId(order.getOrderId());
		orderDTO.setAddressId(order.getAddressId());
		orderDTO.setCreatedAt(order.getCreatedAt());
		orderDTO.setDiscountAmount(order.getDiscountAmount());
		orderDTO.setId(order.getId());	
		orderDTO.setOrderDate(order.getOrderDate());
		orderDTO.setOrderItems(order.getOrderItems());
		orderDTO.setPaymentMethod(order.getPaymentMethod());
		orderDTO.setPaymentStatus(order.getPaymentStatus());
		orderDTO.setShippingCharge(order.getShippingCharge());
		orderDTO.setStatus(order.getStatus());
		orderDTO.setSubtotal(order.getSubtotal());
		orderDTO.setTaxAmount(order.getTaxAmount());
		orderDTO.setTotalAmount(order.getTotalAmount());
		orderDTO.setUserId(order.getUserId());
	
		return orderDTO;
	}
	
	public static Order toEntity(OrderDTO orderDTO) {
		Order order = new Order();
		order.setOrderId(orderDTO.getOrderId());
		order.setAddressId(orderDTO.getAddressId());
		order.setCreatedAt(orderDTO.getCreatedAt());
		order.setDiscountAmount(orderDTO.getDiscountAmount());
		order.setId(null);	
		order.setOrderDate(orderDTO.getOrderDate());
		order.setOrderItems(orderDTO.getOrderItems());
		order.setPaymentMethod(orderDTO.getPaymentMethod());
		order.setPaymentStatus(orderDTO.getPaymentStatus());
		order.setShippingCharge(orderDTO.getShippingCharge());
		order.setStatus(orderDTO.getStatus());
		order.setSubtotal(orderDTO.getSubtotal());
		order.setTaxAmount(orderDTO.getTaxAmount());
		order.setTotalAmount(orderDTO.getTotalAmount());
		order.setUserId(orderDTO.getUserId());
	
		return order;
	}
	
}
