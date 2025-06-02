package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseDTO {
    private String id;
    private String name;
    private String location;
    private LocalDateTime createdAt;
}