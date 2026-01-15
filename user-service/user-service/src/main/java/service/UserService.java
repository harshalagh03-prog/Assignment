package com.example.userservice.service;

import com.example.userservice.dto.UserResponse;

public interface UserService {
    UserResponse getUser(Long id);
}

