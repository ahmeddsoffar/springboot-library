package com.soffar.mylibraryspring.controller;

import com.soffar.mylibraryspring.dto.LoginRequest;
import com.soffar.mylibraryspring.dto.SignupRequest;
import com.soffar.mylibraryspring.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest Request) {
        //return userService.registerUser(Request);
        return ResponseEntity.ok(userService.registerUser(Request));
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }
}
