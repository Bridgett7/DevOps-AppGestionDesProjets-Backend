package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.*;

class ProjetDTOTest {

    @Test
    void testFromEntity() {
        Projet projet = Projet.builder().id(1L).sujet("DevOps Pipeline").build();
        ProjetDTO dto = ProjetDTO.fromEntity(projet);

        assertEquals(1L, dto.getId());
        assertEquals("DevOps Pipeline", dto.getSujet());
    }

    @Test
    void testToEntity() {
        ProjetDTO dto = ProjetDTO.builder().id(1L).sujet("DevOps Pipeline").build();
        Projet entity = dto.toEntity();

        assertEquals(1L, entity.getId());
        assertEquals("DevOps Pipeline", entity.getSujet());
    }
}
