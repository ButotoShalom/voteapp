// package com.vote.app.exception;

// public class ResourceNotFoundException {

// }
// Custom exceptions
package com.vote.app.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}