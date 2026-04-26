package com.paymentservice.rest;

import com.paymentservice.dto.request.RefundRequestDto;
import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.dto.response.WalletResponseDto;
import com.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/topup")
    public ResponseEntity<TransactionResponseDto> topUp(@Valid @RequestBody
                                                        TransactionRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.topUp(requestDto));
    }

    @PostMapping("/purchase")
    public ResponseEntity<TransactionResponseDto> purchase(@Valid @RequestBody TransactionRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.purchase(requestDto));
    }

    @PostMapping("/refund")
    public ResponseEntity<TransactionResponseDto> refund(@Valid @RequestBody RefundRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.refund(requestDto));
    }

    @GetMapping("/wallet/{userId}")
    public ResponseEntity<WalletResponseDto> getWallet(@PathVariable UUID userId) {
        return ResponseEntity.ok(paymentService.getWallet(userId));
    }

    @GetMapping("/transactions/{userId}")
    public ResponseEntity<List<TransactionResponseDto>> getTransactions(@PathVariable UUID userId) {
        return ResponseEntity.ok(paymentService.getTransactions(userId));
    }
}
