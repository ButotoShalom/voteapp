// package com.vote.app.service;

// public class CommuneService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CommuneRequest;
import com.vote.app.entity.Commune;

import java.util.List;

public interface CommuneService {
    Commune createCommune(CommuneRequest request);

    Commune updateCommune(Long id, CommuneRequest request);

    void deleteCommune(Long id);

    List<Commune> getAllCommunes();

    Commune getCommuneById(Long id);

    List<Commune> getCommunesByProvince(Long provinceId);
}