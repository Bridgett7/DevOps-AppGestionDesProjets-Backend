package tn.esprit.backend.dto;

import lombok.*;
import tn.esprit.backend.entity.Equipe;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EquipeDTO {
    private Long id;
    private String nom;
    private String specialite;
    private Long entrepriseId;

    public static EquipeDTO fromEntity(Equipe equipe) {
        return EquipeDTO.builder()
                .id(equipe.getId())
                .nom(equipe.getNom())
                .specialite(equipe.getSpecialite())
                .entrepriseId(equipe.getEntreprise() != null ? equipe.getEntreprise().getId() : null)
                .build();
    }

    public Equipe toEntity() {
        return Equipe.builder()
                .id(this.id)
                .nom(this.nom)
                .specialite(this.specialite)
                .build();
    }
}
