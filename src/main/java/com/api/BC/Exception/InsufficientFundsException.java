package com.api.BC.Exception;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(Double balance, Double requestedAmount) {
        super(String.format(
                "Insufficient funds. Current balance: %.2f, requested withdrawal: %.2f",
                balance, requestedAmount));
    }
}
