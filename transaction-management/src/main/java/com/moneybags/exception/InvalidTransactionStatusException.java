package com.moneybags.exception;

public class InvalidTransactionStatusException extends Throwable {
    public InvalidTransactionStatusException(String message) {
        super(message);
    }
}
