// package com.vote.app.dto.request;

// public class ElectionStatusRequest {

// }
package com.vote.app.dto.request;

import com.vote.app.enums.StatutElection;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ElectionStatusRequest {
    @NotNull
    private StatutElection statut;
}