package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDTO {
    private String id;
    private String userId;         // ref to UserDTO.id
    private String variantId;      // ref to ProductVariantDTO.id
    private Integer quantity;
    private LocalDateTime addedAt;
}