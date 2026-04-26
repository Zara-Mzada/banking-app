package com.authservice.mapper;

import com.authservice.dao.entity.UserCredential;
import com.authservice.dto.request.RegisterRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserCredentialMapper {
    private final PasswordEncoder passwordEncoder;

    public UserCredential dtoToEntity(RegisterRequestDto requestDto){
        return UserCredential.builder()
                .userId(requestDto.getUserId())
                .username(requestDto.getUsername())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .build();
    }
}
