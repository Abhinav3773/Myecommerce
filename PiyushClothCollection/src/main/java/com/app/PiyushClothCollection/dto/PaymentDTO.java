package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private String id;
    private String orderId;         // ref to OrderDTO.id
    private BigDecimal amount;
    private Method method;
    private Status status;
    private String transactionId;   // nullable
    private LocalDateTime createdAt;

    public enum Method {
        COD,
        UPI,
        NETBANKING,
        CARD
    }

    public enum Status {
        PENDING,
        COMPLETED,
        FAILED,
        REFUNDED
    }
}