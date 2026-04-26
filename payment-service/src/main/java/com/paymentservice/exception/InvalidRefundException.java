package com.paymentservice.exception;

import java.math.BigDecimal;

public class InvalidRefundException extends PaymentException {
    public InvalidRefundException(String message) {

        super(message);
    }

    public InvalidRefundException(BigDecimal refundable, BigDecimal requested) {
        super("Refund amount exceeds refundable. Refundable: " +
                refundable + " AZN, Requested: " + requested + " AZN");
    }
}
