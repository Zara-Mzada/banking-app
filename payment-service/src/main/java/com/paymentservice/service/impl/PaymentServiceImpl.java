package com.paymentservice.service.impl;

import com.paymentservice.dao.entity.Wallet;
import com.paymentservice.dao.repository.TransactionRepository;
import com.paymentservice.dao.repository.WalletRepository;
import com.paymentservice.dto.request.RefundRequestDto;
import com.paymentservice.dto.request.TransactionRequestDto;
import com.paymentservice.dto.response.TransactionResponseDto;
import com.paymentservice.dto.response.WalletResponseDto;
import com.paymentservice.enums.TransactionType;
import com.paymentservice.exception.WalletNotFoundException;
import com.paymentservice.mapper.TransactionMapper;
import com.paymentservice.mapper.WalletMapper;
import com.paymentservice.service.PaymentService;
import com.paymentservice.strategy.RefundStrategy;
import com.paymentservice.strategy.TransactionStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final TransactionStrategyFactory strategyFactory;
    private final RefundStrategy refundStrategy;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final WalletMapper walletMapper;
    private final TransactionMapper transactionMapper;

    @Override
    public TransactionResponseDto topUp(TransactionRequestDto requestDto) {
        return strategyFactory.getStrategy(TransactionType.TOP_UP).execute(requestDto);
    }

    @Override
    public TransactionResponseDto purchase(TransactionRequestDto requestDto) {
        return strategyFactory.getStrategy(TransactionType.PURCHASE).execute(requestDto);
    }

    @Override
    public TransactionResponseDto refund(RefundRequestDto requestDto) {
        return refundStrategy.execute(requestDto);
    }

    @Override
    public WalletResponseDto getWallet(UUID userId) {
        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new WalletNotFoundException(userId));
        return walletMapper.entityToDto(wallet);
    }

    @Override
    public List<TransactionResponseDto> getTransactions(UUID userId) {
        return walletRepository.findByUserId(userId)
                .map(wallet -> transactionRepository
                        .findByWalletIdOrderByCreatedAtDesc(wallet.getId())
                        .stream()
                        .map((r)-> transactionMapper.entityToDto(r))
                        .collect(Collectors.toList()))
                .orElseThrow(() -> new WalletNotFoundException(userId));
    }
}
