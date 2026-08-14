// package com.vote.app.dto.request;

// public class PartiPolitiqueRequest {

// }
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PartiPolitiqueRequest {
    @NotBlank
    private String nom;
    @NotBlank
    private String sigle;
    private String logo;
}