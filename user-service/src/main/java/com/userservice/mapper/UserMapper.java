package com.userservice.mapper;

import com.userservice.dao.entity.User;
import com.userservice.dto.request.UserRegisterRequestDto;
import com.userservice.dto.response.UserResponseDto;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDto entityToDto(User user) {
        return UserResponseDto.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .dob(user.getDob())
                .gsmNumber(user.getGsmNumber())
                .build();
    }

    public User dtoToEntity(UserRegisterRequestDto requestDto) {
        return User.builder()
                .firstName(requestDto.getFirstName())
                .lastName(requestDto.getLastName())
                .dob(requestDto.getDob())
                .gsmNumber(requestDto.getGsmNumber())
                .build();
    }
}
