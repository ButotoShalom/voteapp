package com.vote.app.dto.response;

import lombok.Data;

// @Data
// public class CandidatResultDto {

// }

@Data
public class CandidatResultDto {
    private CandidatDto candidat;
    private Long voteCount;
}