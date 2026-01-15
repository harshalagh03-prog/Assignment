package com.example.userservice.dto;

public record UserResponse(
        Long id,
        String user_name,
        String email,
        String internalId
) {}

