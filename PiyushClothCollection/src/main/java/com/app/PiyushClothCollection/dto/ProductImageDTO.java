package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImageDTO {
    private String id;
    private String productId;       // ref to ProductDTO.id
    private String url;
    private Boolean isPrimary;
    private LocalDateTime createdAt;
}

