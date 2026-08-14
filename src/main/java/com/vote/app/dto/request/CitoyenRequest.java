// package com.vote.app.dto.request;

// public class CitoyenRequest {

// }
package com.vote.app.dto.request;

import com.vote.app.enums.Sexe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Date;

@Data
public class CitoyenRequest {
    @NotBlank
    private String numeroCarte;
    @NotBlank
    private String nom;
    @NotBlank
    private String prenom;
    private Sexe sexe;
    private Date dateNaissance;
    private String photo;
    @NotNull
    private Long provinceId;
    @NotNull
    private Long communeId;
}