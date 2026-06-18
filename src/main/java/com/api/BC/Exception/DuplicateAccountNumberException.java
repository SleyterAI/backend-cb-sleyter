package com.api.BC.Exception;


public class DuplicateAccountNumberException extends RuntimeException {

    public DuplicateAccountNumberException(int accountNumber) {
        super("An account already exists with account number: " + accountNumber);
    }
}
