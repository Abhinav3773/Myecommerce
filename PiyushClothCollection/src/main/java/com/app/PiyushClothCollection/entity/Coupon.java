package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "coupons")
public class Coupon {

    @Id
    private String id;

    private String code;

    private String description; // nullable

    private Integer discountPercent; // nullable

    private BigDecimal discountAmount; // nullable

    private BigDecimal minOrderAmount; // default 0 if missing

    private LocalDate startDate; // nullable

    private LocalDate endDate; // nullable

    private Integer usageLimit; // nullable

    private Integer usagePerUser; // nullable

    private LocalDate createdAt;
}

