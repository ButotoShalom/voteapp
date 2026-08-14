// package com.vote.app.exception;

// public class ErrorResponse {

// }
// ErrorResponse.java
package com.vote.app.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String code;
    private String message;
}