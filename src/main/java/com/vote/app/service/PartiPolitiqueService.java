// package com.vote.app.service;

// public class PartiPolitiqueService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.PartiPolitiqueRequest;
import com.vote.app.entity.PartiPolitique;

import java.util.List;

public interface PartiPolitiqueService {
    PartiPolitique createParti(PartiPolitiqueRequest request);

    PartiPolitique updateParti(Long id, PartiPolitiqueRequest request);

    void deleteParti(Long id);

    List<PartiPolitique> getAllPartis();

    PartiPolitique getPartiById(Long id);
}