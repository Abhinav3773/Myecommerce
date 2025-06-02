package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "addresses")
public class Address {
	
	// First commit - Abhinav

    @Id
    private String id;

    @DBRef
    private User user;

    private String line1;

    private String line2; // nullable

    private String city;

    private String state;

    private String zip;

    private String country;

    private LocalDateTime createdAt;
}
