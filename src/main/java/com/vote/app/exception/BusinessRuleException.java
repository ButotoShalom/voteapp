// package com.vote.app.exception;

// public class BusinessRuleException {

// }

package com.vote.app.exception;

public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String message) {
        super(message);
    }
}