// package com.vote.app.service;

// public class CitoyenManagementService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CitoyenRequest;
import com.vote.app.entity.Citoyen;

import java.util.List;

public interface CitoyenManagementService {
    Citoyen createCitoyen(CitoyenRequest request);

    Citoyen updateCitoyen(Long id, CitoyenRequest request);

    void deleteCitoyen(Long id);

    List<Citoyen> getAllCitoyens();

    Citoyen getCitoyenById(Long id);
}