package com.soffar.mylibraryspring.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity //marks el class as database entity b2ol el JPA eno da bytklm m3a el db
@Table(name = "users") //Links the class to a specific table (e.g., "users") in the database.
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}

