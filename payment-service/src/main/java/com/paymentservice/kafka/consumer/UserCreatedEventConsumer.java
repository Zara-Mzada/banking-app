package com.paymentservice.kafka.consumer;

import com.paymentservice.dao.entity.Wallet;
import com.paymentservice.dao.repository.WalletRepository;
import com.paymentservice.kafka.event.UserCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserCreatedEventConsumer {
    private final WalletRepository walletRepository;

    @KafkaListener(
            topics = "${kafka.topics.user-created}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleUserCreated(UserCreatedEvent event) {

        if (walletRepository.existsByUserId(event.getUserId())) {
            return;
        }

        Wallet wallet = Wallet.builder()
                .userId(event.getUserId())
                .build();

        walletRepository.save(wallet);
    }
}
