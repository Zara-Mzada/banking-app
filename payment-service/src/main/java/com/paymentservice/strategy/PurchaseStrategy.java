package com.paymentservice.strategy;

import com.paymentservice.dao.entity.Transaction;
import com.paymentservice.dao.entity.Wallet;
import com.paymentservice.dao.repository.TransactionRepository;
import com.paymentservice.dao.repository.WalletRepository;
import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.enums.TransactionType;
import com.paymentservice.exception.InsufficientBalanceException;
import com.paymentservice.exception.WalletNotFoundException;
import com.paymentservice.mapper.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PurchaseStrategy implements TransactionStrategy{
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    public TransactionResponseDto execute(TransactionRequestDto request) {
        Wallet wallet = walletRepository.findByUserId(request.getUserId())
                .orElseThrow(()-> new WalletNotFoundException(request.getUserId()));

        if(wallet.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(wallet.getBalance(), request.getAmount());
        }

        wallet.debit(request.getAmount());
        walletRepository.save(wallet);

        Transaction transaction = Transaction.builder()
                .wallet(wallet)
                .amount(request.getAmount())
                .type(TransactionType.PURCHASE)
                .build();

        Transaction saved = transactionRepository.save(transaction);

        return transactionMapper.entityToDto(saved);
    }

    @Override
    public TransactionType getType() {
        return TransactionType.PURCHASE;
    }
}
