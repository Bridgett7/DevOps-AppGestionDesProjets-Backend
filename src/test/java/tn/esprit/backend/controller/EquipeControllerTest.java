package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController equipeController;

    @Test
    void testAddEquipe() {
        EquipeDTO dto = EquipeDTO.builder().nom("DevOps").specialite("CI/CD").build();
        when(equipeService.addEquipe(any())).thenReturn(
                Equipe.builder().id(1L).nom("DevOps").specialite("CI/CD").build());

        EquipeDTO result = equipeController.addEquipe(dto);

        assertEquals(1L, result.getId());
        assertEquals("DevOps", result.getNom());
    }

    @Test
    void testUpdateEquipe() {
        EquipeDTO dto = EquipeDTO.builder().id(1L).nom("Updated").specialite("Cloud").build();
        when(equipeService.updateEquipe(any())).thenReturn(
                Equipe.builder().id(1L).nom("Updated").specialite("Cloud").build());

        EquipeDTO result = equipeController.updateEquipe(dto);

        assertEquals("Updated", result.getNom());
    }

    @Test
    void testDeleteEquipe() {
        equipeController.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        when(equipeService.getEquipeById(1L)).thenReturn(
                Equipe.builder().id(1L).nom("DevOps").build());

        EquipeDTO result = equipeController.getEquipeById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllEquipes() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(
                Equipe.builder().id(1L).build(), Equipe.builder().id(2L).build()));

        assertEquals(2, equipeController.getAllEquipes().size());
    }

    @Test
    void testGetEquipesByEntreprise() {
        when(equipeService.getEquipesByEntreprise(10L)).thenReturn(List.of(
                Equipe.builder().id(1L).build()));

        assertEquals(1, equipeController.getEquipesByEntreprise(10L).size());
    }

    @Test
    void testAssignEquipeToEntreprise() {
        when(equipeService.assignEquipeToEntreprise(1L, 10L)).thenReturn(
                Equipe.builder().id(1L).nom("DevOps").build());

        EquipeDTO result = equipeController.assignEquipeToEntreprise(1L, 10L);

        assertNotNull(result);
    }

    @Test
    void testAssignEquipeToProjet() {
        when(equipeService.assignEquipeToProjet(1L, 5L)).thenReturn(
                Equipe.builder().id(1L).nom("DevOps").build());

        EquipeDTO result = equipeController.assignEquipeToProjet(1L, 5L);

        assertNotNull(result);
    }
}
