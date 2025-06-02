package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String name;

    private String email;

    private String passwordHash;

    /**
     * Either "USER" or "ADMIN"
     */
    private Role role;

    private LocalDateTime createdAt;

    public enum Role {
        USER,
        ADMIN
    }
}

