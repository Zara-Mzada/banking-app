package com.authservice.service;

import com.authservice.dto.request.LoginRequestDto;
import com.authservice.dto.request.RegisterRequestDto;
import com.authservice.dto.response.AuthResponseDto;

public interface AuthService {

    AuthResponseDto register(RegisterRequestDto request);

    AuthResponseDto login(LoginRequestDto request);
}
