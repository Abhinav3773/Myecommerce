package com.app.PiyushClothCollection.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDTO {
    private String id;
    private String userId;     // ref to UserDTO.id
    private String line1;
    private String line2;      // nullable
    private String city;
    private String state;
    private String zip;
    private String country;
    private LocalDateTime createdAt;
}
