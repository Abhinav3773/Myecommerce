package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishlistItemDTO {
    private String id;
    private String userId;         // ref to UserDTO.id
    private String variantId;      // ref to ProductVariantDTO.id
    private LocalDateTime addedAt;
}
