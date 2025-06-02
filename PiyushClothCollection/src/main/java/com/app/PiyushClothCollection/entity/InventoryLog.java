package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "inventoryLogs")
public class InventoryLog {

    @Id
    private String id;

    @DBRef
    private ProductVariant variant;

    @DBRef
    private Warehouse warehouse; // optional if single-warehouse

    private Integer changeQty;    // positive = stock‐in, negative = stock‐out

    private String reason;        // e.g. “Sale #1234”, “Return”, “Adjustment”

    private String referenceId;   // e.g. order ID, adjustment ID

    private LocalDateTime createdAt;
}