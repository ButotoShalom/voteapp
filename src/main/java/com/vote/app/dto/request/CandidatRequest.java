// package com.vote.app.dto.request;

// public class CandidatRequest {

// }
package com.vote.app.dto.request;

import com.vote.app.enums.TypeCandidat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CandidatRequest {
    @NotBlank
    private String numero;
    @NotNull
    private Long citoyenId;
    @NotNull
    private Long partiPolitiqueId;
    @NotNull
    private TypeCandidat type;
    private Long provinceId; // required for DEPUTE_PROVINCIAL, null for PRESIDENT
    private String slogan;
    private String biographie;
    private String photo;
}