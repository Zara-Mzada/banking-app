package com.paymentservice.strategy;

import com.paymentservice.dao.entity.Transaction;
import com.paymentservice.dao.repository.TransactionRepository;
import com.paymentservice.dao.repository.WalletRepository;
import com.paymentservice.dto.request.RefundRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.enums.TransactionType;
import com.paymentservice.exception.InvalidRefundException;
import com.paymentservice.exception.TransactionNotFoundException;
import com.paymentservice.mapper.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.errors.TransactionalIdNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class RefundStrategy {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Transactional
    public TransactionResponseDto execute(RefundRequestDto requestDto) {
        Transaction main = transactionRepository.findById(requestDto.getReferenceTransactionId())
                .orElseThrow(()->new TransactionNotFoundException(requestDto.getReferenceTransactionId()));

        if(main.getType()!= TransactionType.PURCHASE){
            throw new InvalidRefundException("Only PURCHASE transaction ca be refunded!");
        }

        if(requestDto.getAmount().compareTo(main.getRefundableAmount())>0){
            throw new InvalidRefundException(main.getRefundableAmount(),
                    requestDto.getAmount());
        }

        main.getWallet().credit(requestDto.getAmount());
        walletRepository.save(main.getWallet());

        Transaction refund = Transaction.builder()
                .wallet(main.getWallet())
                .amount(requestDto.getAmount())
                .type(TransactionType.REFUND)
                .referenceTransaction(main)
                .build();

        Transaction saved = transactionRepository.save(refund);

        return transactionMapper.entityToDto(saved);
    }
}
