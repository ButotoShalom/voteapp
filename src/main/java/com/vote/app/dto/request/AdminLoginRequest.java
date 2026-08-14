// package com.vote.app.dto.request;

// public class AdminLoginRequest {

// }
// AdminLoginRequest.java
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminLoginRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}