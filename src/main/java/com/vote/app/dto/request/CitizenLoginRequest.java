// package com.vote.app.dto.request;

// public class CitizenLoginRequest {

// }
// CitizenLoginRequest.java
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CitizenLoginRequest {
    @NotBlank
    private String numeroCarte;
    @NotBlank
    private String nom;
}