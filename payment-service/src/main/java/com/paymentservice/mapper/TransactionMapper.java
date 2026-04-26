package com.paymentservice.mapper;

import com.paymentservice.dao.entity.Transaction;
import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public TransactionResponseDto entityToDto(Transaction transaction) {
        return TransactionResponseDto.builder()
                .id(transaction.getId())
                .walletId(transaction.getWallet().getId())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .refundedAmount(transaction.getRefundedAmount())
                .refundableAmount(transaction.getRefundableAmount())
                .referenceTransactionId(
                        transaction.getReferenceTransaction()!=null
                        ? transaction.getReferenceTransaction().getId()
                        : null
                )
                .build();
    }


}
