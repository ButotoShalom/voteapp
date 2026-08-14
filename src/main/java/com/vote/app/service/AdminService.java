// package com.vote.app.service;

// import com.vote.app.dto.response.ElectionResultDto;

// public interface AdminService {
//     ElectionResultDto getElectionResults(Long electionId);
//     // add other CRUD method signatures as needed
// }
package com.vote.app.service;

import com.vote.app.dto.request.*;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.*;
import com.vote.app.enums.StatutElection;
import com.vote.app.enums.TypeCandidat;

import java.util.List;

public interface AdminService {

    // Province CRUD
    Province createProvince(ProvinceRequest request);

    Province updateProvince(Long id, ProvinceRequest request);

    void deleteProvince(Long id);

    List<Province> getAllProvinces();

    Province getProvinceById(Long id);

    // Commune CRUD
    Commune createCommune(CommuneRequest request);

    Commune updateCommune(Long id, CommuneRequest request);

    void deleteCommune(Long id);

    List<Commune> getAllCommunes();

    Commune getCommuneById(Long id);

    List<Commune> getCommunesByProvince(Long provinceId);

    // Citoyen CRUD
    Citoyen createCitoyen(CitoyenRequest request);

    Citoyen updateCitoyen(Long id, CitoyenRequest request);

    void deleteCitoyen(Long id);

    List<Citoyen> getAllCitoyens();

    Citoyen getCitoyenById(Long id);

    // PartiPolitique CRUD
    PartiPolitique createParti(PartiPolitiqueRequest request);

    PartiPolitique updateParti(Long id, PartiPolitiqueRequest request);

    void deleteParti(Long id);

    List<PartiPolitique> getAllPartis();

    PartiPolitique getPartiById(Long id);

    // Candidat CRUD
    Candidat createCandidat(CandidatRequest request);

    Candidat updateCandidat(Long id, CandidatRequest request);

    void deleteCandidat(Long id);

    List<Candidat> getAllCandidats();

    Candidat getCandidatById(Long id);

    List<Candidat> getCandidatsByTypeAndProvince(TypeCandidat type, Long provinceId);

    // Election CRUD
    Election createElection(ElectionRequest request);

    Election updateElection(Long id, ElectionRequest request);

    void deleteElection(Long id);

    List<Election> getAllElections();

    Election getElectionById(Long id);

    Election updateElectionStatus(Long id, StatutElection newStatus);

    // Results
    ElectionResultDto getElectionResults(Long electionId);
}