// public class CandidatMapper {

// }
// CandidatMapper.java
package com.vote.app.mapper;

import com.vote.app.entity.Candidat;
import com.vote.app.dto.response.CandidatDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CandidatMapper {
    CandidatMapper INSTANCE = Mappers.getMapper(CandidatMapper.class);

    @Mapping(source = "citoyen.nom", target = "nom")
    @Mapping(source = "citoyen.prenom", target = "prenom")
    @Mapping(source = "partiPolitique.sigle", target = "partiSigle")
    @Mapping(source = "province.libelle", target = "provinceLibelle")
    CandidatDto toDto(Candidat candidat);
}