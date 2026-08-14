// package com.vote.app.dto.response;

// public class CandidatDto {

// }
// CandidatDto.java
package com.vote.app.dto.response;

import com.vote.app.enums.TypeCandidat;
import lombok.Data;

@Data
public class CandidatDto {
    private Long id;
    private String numero;
    private String nom; // from citoyen
    private String prenom; // from citoyen
    private String partiSigle;
    private String slogan;
    private String photo;
    private TypeCandidat type;
    private String provinceLibelle; // if provincial
}