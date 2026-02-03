package com.example.spring_boot_demo.controllers;

import com.example.spring_boot_demo.entity.UserEntity;

import com.example.spring_boot_demo.security.JwtUtill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtUtill jwtUtill;
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserEntity user){
        try {
            Authentication authentication= authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));
            UserDetails userDetails=(UserDetails) authentication.getPrincipal();
            String token=jwtUtill.generateToken(userDetails);
            return ResponseEntity.ok(Map.of("token",token));
        }
        catch (Exception e){
            return new ResponseEntity<>(Map.of("error","Invalid username or password"),HttpStatus.UNAUTHORIZED);
        }

    }
}
