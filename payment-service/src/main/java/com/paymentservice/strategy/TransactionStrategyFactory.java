package com.paymentservice.strategy;

import com.paymentservice.enums.TransactionType;
import com.paymentservice.exception.PaymentException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class TransactionStrategyFactory {
    private final Map<TransactionType, TransactionStrategy> strategies;

    public TransactionStrategyFactory(List<TransactionStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(TransactionStrategy::getType, Function.identity()));
    }

    public TransactionStrategy getStrategy(TransactionType type) {
        TransactionStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new PaymentException("No strategy found for type: " + type);
        }
        return strategy;
    }
}
