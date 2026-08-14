// package com.vote.app.dto.request;

// public class VoteRequest {

// }
// VoteRequest.java
package com.vote.app.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequest {
    @NotNull
    private Long provincialCandidatId;
    @NotNull
    private Long presidentialCandidatId;
}