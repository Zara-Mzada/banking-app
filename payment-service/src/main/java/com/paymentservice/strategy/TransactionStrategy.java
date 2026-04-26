package com.paymentservice.strategy;

import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.enums.TransactionType;

public interface TransactionStrategy {
    TransactionResponseDto execute(TransactionRequestDto request);
    TransactionType getType();
}
