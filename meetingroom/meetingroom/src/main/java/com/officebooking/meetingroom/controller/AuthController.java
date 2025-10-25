

package com.officebooking.meetingroom.controller;

import com.officebooking.meetingroom.model.User;
import com.officebooking.meetingroom.repository.UserRepository;
import com.officebooking.meetingroom.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserRepository userRepository;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully!";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
        User dbUser = userRepository.findByEmail(user.getEmail()).orElseThrow();
       // String token = jwtUtil.generateToken(dbUser.getEmail(), dbUser.getRole());
        //return Map.of("token", token, "role", dbUser.getRole(), "id", dbUser.getId().toString());
        String token = jwtUtil.generateToken(dbUser.getEmail(), dbUser.getRole().name());
        return Map.of(
            "token", token,
            "role", dbUser.getRole().name(),
            "id", String.valueOf(dbUser.getId())
        );
        
    }
}
