package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "payments")
public class Payment {

    @Id
    private String id;

    @DBRef
    private Order order;

    private BigDecimal amount;

    private Method method;

    private Status status;

    private String transactionId; // from gateway, if any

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
