package tn.esprit.backend.dto;

import lombok.*;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProjetDetailleDTO {
    private Long id;
    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;
    private Long projetId;

    public static ProjetDetailleDTO fromEntity(ProjetDetaille projetDetaille) {
        return ProjetDetailleDTO.builder()
                .id(projetDetaille.getId())
                .description(projetDetaille.getDescription())
                .technologie(projetDetaille.getTechnologie())
                .coutProvisoire(projetDetaille.getCoutProvisoire())
                .dateDebut(projetDetaille.getDateDebut())
                .projetId(projetDetaille.getProjet() != null ? projetDetaille.getProjet().getId() : null)
                .build();
    }

    public ProjetDetaille toEntity() {
        return ProjetDetaille.builder()
                .id(this.id)
                .description(this.description)
                .technologie(this.technologie)
                .coutProvisoire(this.coutProvisoire)
                .dateDebut(this.dateDebut)
                .build();
    }
}
