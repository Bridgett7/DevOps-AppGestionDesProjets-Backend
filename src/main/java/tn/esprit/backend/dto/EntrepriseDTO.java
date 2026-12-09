package tn.esprit.backend.dto;

import lombok.*;
import tn.esprit.backend.entity.Entreprise;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EntrepriseDTO {
    private Long id;
    private String nom;
    private String adresse;

    public static EntrepriseDTO fromEntity(Entreprise entreprise) {
        return EntrepriseDTO.builder()
                .id(entreprise.getId())
                .nom(entreprise.getNom())
                .adresse(entreprise.getAdresse())
                .build();
    }

    public Entreprise toEntity() {
        return Entreprise.builder()
                .id(this.id)
                .nom(this.nom)
                .adresse(this.adresse)
                .build();
    }
}
