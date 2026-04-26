package com.userservice.service;

import com.userservice.dto.request.UserRegisterRequestDto;
import com.userservice.dto.response.UserResponseDto;

import java.util.UUID;

public interface UserService {
    UserResponseDto register(UserRegisterRequestDto request);

    UserResponseDto getUserById(UUID id);
}
