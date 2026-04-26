package com.paymentservice.exception;

import java.util.UUID;

public class WalletNotFoundException extends PaymentException {
    public WalletNotFoundException(UUID userId) {

        super("Wallet not found for userId: " + userId);
    }
}
