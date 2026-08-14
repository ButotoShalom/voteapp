// package com.vote.app.service;

// public class CandidatService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CandidatRequest;
import com.vote.app.entity.Candidat;
import com.vote.app.enums.TypeCandidat;

import java.util.List;

public interface CandidatService {
    Candidat createCandidat(CandidatRequest request);

    Candidat updateCandidat(Long id, CandidatRequest request);

    void deleteCandidat(Long id);

    List<Candidat> getAllCandidats();

    Candidat getCandidatById(Long id);

    List<Candidat> getCandidatsByTypeAndProvince(TypeCandidat type, Long provinceId);
}