package com.moneybags.exception;

public class InvalidTransactionException extends Throwable {
    public InvalidTransactionException(String message) {
        super(message);
    }
}
