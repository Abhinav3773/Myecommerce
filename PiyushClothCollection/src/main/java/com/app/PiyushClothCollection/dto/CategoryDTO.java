package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDTO {
    private String id;
    private String name;
    private String description; // nullable
    private String imageUrl;    // nullable
    private LocalDateTime createdAt;
}
