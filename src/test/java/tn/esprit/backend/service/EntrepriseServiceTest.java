package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        Entreprise e = Entreprise.builder().nom("Esprit").adresse("Tunis").build();
        Entreprise saved = Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        when(entrepriseRepository.save(e)).thenReturn(saved);

        Entreprise result = entrepriseService.addEntreprise(e);

        assertEquals(1L, result.getId());
        assertEquals("Esprit", result.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertNotNull(result);
        assertEquals("Esprit", result.getNom());
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(99L);

        assertNull(result);
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(
                Entreprise.builder().id(1L).nom("A").build(),
                Entreprise.builder().id(2L).nom("B").build()
        ));

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertEquals(2, result.size());
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }
}
