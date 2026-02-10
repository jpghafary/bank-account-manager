package com.bank.account.manager.domain.exception;

public class OverDraftLimitReachedException extends RuntimeException {
    public OverDraftLimitReachedException(String message) {
        super(message);
    }
}
