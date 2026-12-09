package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController projetController;

    @Test
    void testAddProjet() {
        ProjetDTO dto = ProjetDTO.builder().sujet("Pipeline").build();
        when(projetService.addProjet(any())).thenReturn(
                Projet.builder().id(1L).sujet("Pipeline").build());

        ProjetDTO result = projetController.addProjet(dto);

        assertEquals(1L, result.getId());
        assertEquals("Pipeline", result.getSujet());
    }

    @Test
    void testUpdateProjet() {
        ProjetDTO dto = ProjetDTO.builder().id(1L).sujet("Updated").build();
        when(projetService.updateProjet(any())).thenReturn(
                Projet.builder().id(1L).sujet("Updated").build());

        ProjetDTO result = projetController.updateProjet(dto);

        assertEquals("Updated", result.getSujet());
    }

    @Test
    void testDeleteProjet() {
        projetController.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        when(projetService.getProjetById(1L)).thenReturn(
                Projet.builder().id(1L).sujet("Pipeline").build());

        ProjetDTO result = projetController.getProjetById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllProjets() {
        when(projetService.getAllProjets()).thenReturn(List.of(
                Projet.builder().id(1L).build(), Projet.builder().id(2L).build()));

        assertEquals(2, projetController.getAllProjets().size());
    }
}
