package com.userservice.service.impl;

import com.userservice.client.AuthClient;
import com.userservice.dao.entity.User;
import com.userservice.dao.repository.UserRepository;
import com.userservice.dto.request.AuthRegisterRequestDto;
import com.userservice.dto.request.UserRegisterRequestDto;
import com.userservice.dto.response.UserResponseDto;
import com.userservice.exception.GsmExistsException;
import com.userservice.exception.UserNotFoundException;
import com.userservice.kafka.event.UserCreatedEvent;
import com.userservice.kafka.producer.UserEventProducer;
import com.userservice.mapper.UserMapper;
import com.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final UserEventProducer producer;
    private final AuthClient authClient;

    @Override
    @Transactional
    public UserResponseDto register(UserRegisterRequestDto request) {
        if(userRepository.existsByGsmNumber(request.getGsmNumber())){
            throw new GsmExistsException(request.getGsmNumber());
        }

        User savedUser = userRepository.save(mapper.dtoToEntity(request));

        AuthRegisterRequestDto authRequest = new AuthRegisterRequestDto(
                savedUser.getId(),
                request.getUsername(),
                request.getPassword()
        );

        try {
            authClient.register(authRequest);
            log.info("Auth credentials registered for userId: {}", savedUser.getId());

        }
        catch (Exception e) {
            log.error("Failed to register auth credentials: {}", e.getMessage());
            log.error("Full error: ", e);
            throw new RuntimeException("Failed to register auth credentials!");
        }

        UserCreatedEvent event = UserCreatedEvent.builder()
                .userId(savedUser.getId())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .gsmNumber(savedUser.getGsmNumber())
                .build();

        try {
            producer.publishUserCreated(event);
        } catch (Exception e) {
            log.error("Failed to publish Kafka event for userId: {} — {}", savedUser.getId(), e.getMessage());
        }

        return mapper.entityToDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return mapper.entityToDto(user);
    }
}
