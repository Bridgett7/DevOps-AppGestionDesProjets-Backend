package tn.esprit.backend.dto;

import lombok.*;
import tn.esprit.backend.entity.Projet;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProjetDTO {
    private Long id;
    private String sujet;

    public static ProjetDTO fromEntity(Projet projet) {
        return ProjetDTO.builder()
                .id(projet.getId())
                .sujet(projet.getSujet())
                .build();
    }

    public Projet toEntity() {
        return Projet.builder()
                .id(this.id)
                .sujet(this.sujet)
                .build();
    }
}
