// package com.vote.app.dto.request;

// public class ProvinceRequest {

// }
// ProvinceRequest.java (for admin create/update)
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProvinceRequest {
    @NotBlank
    private String code;
    @NotBlank
    private String libelle;
    private Integer population;
}