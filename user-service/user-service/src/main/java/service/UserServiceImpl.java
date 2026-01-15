package com.example.userservice.service.impl;

import com.example.userservice.dto.UserResponse;
import com.example.userservice.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public UserResponse getUser(Long id) {
        return new UserResponse(
                id,
                "john_doe",
                "john@email.com",
                "INT-778899"
        );
    }
}

