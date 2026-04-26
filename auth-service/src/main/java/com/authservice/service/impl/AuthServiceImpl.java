package com.authservice.service.impl;

import com.authservice.dao.entity.UserCredential;
import com.authservice.dao.repository.UserCredentialsRepository;
import com.authservice.dto.request.LoginRequestDto;
import com.authservice.dto.request.RegisterRequestDto;
import com.authservice.dto.response.AuthResponseDto;
import com.authservice.exception.InvalidCredentialsException;
import com.authservice.exception.UsernameExistsException;
import com.authservice.mapper.UserCredentialMapper;
import com.authservice.service.AuthService;
import com.authservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserCredentialsRepository userCredentialsRepository;
    private final UserCredentialMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public AuthResponseDto register(RegisterRequestDto request) {
        if(userCredentialsRepository.existsByUsername(request.getUsername())){
            throw new UsernameExistsException(request.getUsername());
        }

        userCredentialsRepository.save(mapper.dtoToEntity(request));

        return AuthResponseDto.builder()
                .token(jwtUtil.generateToken(request.getUsername(), request.getUserId()))
                .username(request.getUsername())
                .message("Registration is successful!")
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDto login(LoginRequestDto request) {
        UserCredential user = userCredentialsRepository.findByUsername(request.getUsername())
                .orElseThrow(InvalidCredentialsException::new);

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException();
        }

        return AuthResponseDto.builder()
                .token(jwtUtil.generateToken(request.getUsername(), user.getUserId()))
                .username(request.getUsername())
                .message("Login is successful!")
                .build();
    }
}
