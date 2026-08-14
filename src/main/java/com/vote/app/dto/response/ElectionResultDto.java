// ElectionResultDto.java (and inner CandidatResultDto)
package com.vote.app.dto.response;

import lombok.Data;
import java.util.List;

@Data
public class ElectionResultDto {
    private Long electionId;
    private String electionTitle;
    private List<CandidatResultDto> presidentResults;
    private List<CandidatResultDto> provincialResults;
}
