package com.paymentservice.dto.response;

import com.paymentservice.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponseDto {
    private UUID id;
    private UUID walletId;
    private TransactionType type;
    private BigDecimal amount;
    private BigDecimal refundedAmount;
    private BigDecimal refundableAmount;
    private UUID referenceTransactionId;
    private LocalDateTime createdAt;
}
