package com.soffar.mylibraryspring.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
}

//A DTO (like SignupRequest) is a simple object that holds
// just the data (e.g., username, password) needed to pass between parts of your app,
// keeping the full User entity private and secure.
