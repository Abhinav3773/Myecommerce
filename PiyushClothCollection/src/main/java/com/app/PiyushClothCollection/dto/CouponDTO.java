package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CouponDTO {
    private String id;
    private String code;
    private String description;      // nullable
    private Integer discountPercent; // nullable
    private BigDecimal discountAmount; // nullable
    private BigDecimal minOrderAmount;
    private LocalDate startDate;     // nullable
    private LocalDate endDate;       // nullable
    private Integer usageLimit;      // nullable
    private Integer usagePerUser;    // nullable
    private LocalDate createdAt;
}