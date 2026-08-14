// package com.vote.app.dto.request;

// public class CommuneRequest {

// }
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommuneRequest {
    @NotBlank
    private String code;
    @NotBlank
    private String libelle;
    private Integer population;
    @NotNull
    private Long provinceId;
}