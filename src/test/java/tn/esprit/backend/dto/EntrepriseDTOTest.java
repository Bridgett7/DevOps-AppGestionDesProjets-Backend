package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.*;

class EntrepriseDTOTest {

    @Test
    void testFromEntity() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        EntrepriseDTO dto = EntrepriseDTO.fromEntity(entreprise);

        assertEquals(1L, dto.getId());
        assertEquals("Esprit", dto.getNom());
        assertEquals("Tunis", dto.getAdresse());
    }

    @Test
    void testToEntity() {
        EntrepriseDTO dto = EntrepriseDTO.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        Entreprise entity = dto.toEntity();

        assertEquals(1L, entity.getId());
        assertEquals("Esprit", entity.getNom());
        assertEquals("Tunis", entity.getAdresse());
    }
}
