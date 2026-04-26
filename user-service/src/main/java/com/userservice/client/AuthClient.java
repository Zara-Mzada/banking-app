package com.userservice.client;

import com.userservice.dto.request.AuthRegisterRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "auth-service", url = "${services.auth-service-url}")
public interface AuthClient {
    @PostMapping("/api/v1/auth/register")
    ResponseEntity<String> register (@RequestBody AuthRegisterRequestDto request);
}
