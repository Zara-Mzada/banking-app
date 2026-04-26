package com.paymentservice.exception;

import java.math.BigDecimal;

public class InsufficientBalanceException extends PaymentException {
    public InsufficientBalanceException(BigDecimal available, BigDecimal requested) {

        super("Insufficient balance. Available: " + available +
                " AZN, Requested: " + requested + " AZN");
    }
}
