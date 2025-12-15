package com.ams.assettrackingsystem.controller;

import com.ams.assettrackingsystem.config.JwtTokenProvider;
import com.ams.assettrackingsystem.dto.LoginRequest;
import com.ams.assettrackingsystem.dto.LoginResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    public AuthController(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticateUser(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            String jwt = tokenProvider.generateToken(authentication);
            return ResponseEntity.ok(new LoginResponse("User logged in successfully!", true, jwt));
        } catch (Exception e) {
            return ResponseEntity.status(401).body(new LoginResponse("Invalid credentials", false, null));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<LoginResponse> logoutUser() {
        SecurityContextHolder.clearContext(); // Clear security context
        return ResponseEntity.ok(new LoginResponse("User logged out successfully!", true, null));
    }
}
