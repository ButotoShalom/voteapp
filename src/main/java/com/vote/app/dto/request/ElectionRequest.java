// package com.vote.app.dto.request;

// public class ElectionRequest {

// }
package com.vote.app.dto.request;

import com.vote.app.enums.TypeElection;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ElectionRequest {
    @NotBlank
    private String titre;
    @NotNull
    private TypeElection type;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
}