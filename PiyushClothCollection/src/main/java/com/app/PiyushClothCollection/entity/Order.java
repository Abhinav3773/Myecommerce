package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orders")
public class Order {

    @Id
    private String id;

    @DBRef
    private User user;

    @DBRef
    private Address address;

    private LocalDateTime orderDate;

    private Status status;

    private BigDecimal subtotal;

    private BigDecimal discountAmount; // nullable

    private BigDecimal taxAmount; // nullable

    private BigDecimal shippingCharge; // default 0 if missing

    private BigDecimal totalAmount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private LocalDateTime createdAt;

    /**
     * Optionally embed items if you prefer denormalized documents:
     * @DBRef private List<OrderItem> items;
     */
    // We’ll keep items in a separate collection:
    // 1→N relationship: one Order → many OrderItems 
    @DBRef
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
}
