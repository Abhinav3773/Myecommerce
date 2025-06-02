package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCouponDTO {
    private String id;
    private String orderId;    // ref to OrderDTO.id
    private String couponId;   // ref to CouponDTO.id
    private LocalDateTime createdAt;
}