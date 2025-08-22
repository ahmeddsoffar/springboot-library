package com.soffar.mylibraryspring.service;



import com.soffar.mylibraryspring.config.JwtUtil;
import com.soffar.mylibraryspring.dto.LoginRequest;
import com.soffar.mylibraryspring.dto.SignupRequest;
import com.soffar.mylibraryspring.entity.Role;
import com.soffar.mylibraryspring.entity.User;
import com.soffar.mylibraryspring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    //register
    public String registerUser(SignupRequest request) {
       if (userRepository.existsByUsername(request.getUsername())) {
           return "Username '" + request.getUsername() + "' is already in use";
       }
       User user = User.builder()
               .username(request.getUsername())
               .password(passwordEncoder.encode(request.getPassword()))
               //.password(signupRequest.getPassword())
               .role(Role.USER)
               .build();
       userRepository.save(user);
       return "User '" + request.getUsername() + "' registered successfully";
    }

    //login
    public String login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        System.out.println("Login successful for user: " + user.getUsername());
        return jwtUtil.generateToken(user.getUsername());
    }

}
