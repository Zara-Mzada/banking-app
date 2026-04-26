package com.paymentservice.mapper;

import com.paymentservice.dao.entity.Wallet;
import com.paymentservice.dto.response.WalletResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WalletMapper {
    public WalletResponseDto entityToDto(Wallet wallet) {
        return WalletResponseDto.builder()
                .id(wallet.getId())
                .userId(wallet.getUserId())
                .balance(wallet.getBalance())
                .build();
    }
}
