package com.ams.assettrackingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor; // Add NoArgsConstructor

@Data
@NoArgsConstructor // Add NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String message;
    private boolean success;
    private String token; // New field for JWT token
}
