package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ProjetDetailleDTOTest {

    @Test
    void testFromEntity() {
        Projet projet = Projet.builder().id(5L).build();
        ProjetDetaille entity = ProjetDetaille.builder()
                .id(1L).description("Desc").technologie("Java")
                .coutProvisoire(1000.0).dateDebut(LocalDate.of(2026, 1, 1))
                .projet(projet).build();

        ProjetDetailleDTO dto = ProjetDetailleDTO.fromEntity(entity);

        assertEquals(1L, dto.getId());
        assertEquals("Desc", dto.getDescription());
        assertEquals("Java", dto.getTechnologie());
        assertEquals(1000.0, dto.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 1, 1), dto.getDateDebut());
        assertEquals(5L, dto.getProjetId());
    }

    @Test
    void testFromEntityWithNullProjet() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").build();
        ProjetDetailleDTO dto = ProjetDetailleDTO.fromEntity(entity);

        assertNull(dto.getProjetId());
    }

    @Test
    void testToEntity() {
        ProjetDetailleDTO dto = ProjetDetailleDTO.builder()
                .id(1L).description("Desc").technologie("Java")
                .coutProvisoire(1000.0).dateDebut(LocalDate.of(2026, 1, 1)).build();

        ProjetDetaille entity = dto.toEntity();

        assertEquals(1L, entity.getId());
        assertEquals("Desc", entity.getDescription());
        assertEquals("Java", entity.getTechnologie());
        assertEquals(1000.0, entity.getCoutProvisoire());
    }
}
