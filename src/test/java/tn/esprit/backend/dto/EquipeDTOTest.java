package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

import static org.junit.jupiter.api.Assertions.*;

class EquipeDTOTest {

    @Test
    void testFromEntity() {
        Entreprise entreprise = Entreprise.builder().id(10L).build();
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").specialite("CI/CD").entreprise(entreprise).build();
        EquipeDTO dto = EquipeDTO.fromEntity(equipe);

        assertEquals(1L, dto.getId());
        assertEquals("DevOps", dto.getNom());
        assertEquals("CI/CD", dto.getSpecialite());
        assertEquals(10L, dto.getEntrepriseId());
    }

    @Test
    void testFromEntityWithNullEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").specialite("CI/CD").build();
        EquipeDTO dto = EquipeDTO.fromEntity(equipe);

        assertNull(dto.getEntrepriseId());
    }

    @Test
    void testToEntity() {
        EquipeDTO dto = EquipeDTO.builder().id(1L).nom("DevOps").specialite("CI/CD").build();
        Equipe entity = dto.toEntity();

        assertEquals(1L, entity.getId());
        assertEquals("DevOps", entity.getNom());
        assertEquals("CI/CD", entity.getSpecialite());
    }
}
