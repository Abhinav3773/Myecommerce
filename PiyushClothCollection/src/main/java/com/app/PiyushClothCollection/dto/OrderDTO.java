package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private String id;
    private String userId;         // ref to UserDTO.id
    private String addressId;      // ref to AddressDTO.id
    private LocalDateTime orderDate;
    private Status status;
    private BigDecimal subtotal;
    private BigDecimal discountAmount; // nullable
    private BigDecimal taxAmount;      // nullable
    private BigDecimal shippingCharge;
    private BigDecimal totalAmount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private LocalDateTime createdAt;

    /**
     * Optionally embed item DTOs for convenience.
     */
    private List<OrderItemDTO> orderItems;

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
