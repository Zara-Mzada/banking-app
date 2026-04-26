package com.paymentservice.service;

import com.paymentservice.dto.request.RefundRequestDto;
import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.dto.response.WalletResponseDto;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    TransactionResponseDto topUp(TransactionRequestDto requestDto);
    TransactionResponseDto purchase(TransactionRequestDto requestDto);
    TransactionResponseDto refund(RefundRequestDto requestDto);
    WalletResponseDto getWallet(UUID userId);
    List<TransactionResponseDto> getTransactions(UUID userId);

}
