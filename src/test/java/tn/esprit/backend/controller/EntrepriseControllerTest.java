package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController entrepriseController;

    @Test
    void testAddEntreprise() {
        EntrepriseDTO dto = EntrepriseDTO.builder().nom("Esprit").adresse("Tunis").build();
        when(entrepriseService.addEntreprise(any())).thenReturn(
                Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build());

        EntrepriseDTO result = entrepriseController.addEntreprise(dto);

        assertEquals(1L, result.getId());
        assertEquals("Esprit", result.getNom());
    }

    @Test
    void testUpdateEntreprise() {
        EntrepriseDTO dto = EntrepriseDTO.builder().id(1L).nom("Updated").adresse("Sfax").build();
        when(entrepriseService.updateEntreprise(any())).thenReturn(
                Entreprise.builder().id(1L).nom("Updated").adresse("Sfax").build());

        EntrepriseDTO result = entrepriseController.updateEntreprise(dto);

        assertEquals("Updated", result.getNom());
        assertEquals("Sfax", result.getAdresse());
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseController.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void testGetEntrepriseById() {
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(
                Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build());

        EntrepriseDTO result = entrepriseController.getEntrepriseById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(
                Entreprise.builder().id(1L).nom("A").build(),
                Entreprise.builder().id(2L).nom("B").build()));

        List<EntrepriseDTO> result = entrepriseController.getAllEntreprises();

        assertEquals(2, result.size());
    }
}
