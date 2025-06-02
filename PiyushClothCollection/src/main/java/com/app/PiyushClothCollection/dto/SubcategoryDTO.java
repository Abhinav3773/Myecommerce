package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubcategoryDTO {
    private String id;
    private String categoryId;    // ref to CategoryDTO.id
    private String name;
    private LocalDateTime createdAt;
}
