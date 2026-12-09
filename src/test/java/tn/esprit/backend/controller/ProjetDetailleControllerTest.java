package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController projetDetailleController;

    @Test
    void testAddProjetDetaille() {
        ProjetDetailleDTO dto = ProjetDetailleDTO.builder().description("Desc").technologie("Java").build();
        when(projetDetailleService.addProjetDetaille(any())).thenReturn(
                ProjetDetaille.builder().id(1L).description("Desc").technologie("Java").build());

        ProjetDetailleDTO result = projetDetailleController.addProjetDetaille(dto);

        assertEquals(1L, result.getId());
        assertEquals("Desc", result.getDescription());
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetailleDTO dto = ProjetDetailleDTO.builder().id(1L).description("Updated").build();
        when(projetDetailleService.updateProjetDetaille(any())).thenReturn(
                ProjetDetaille.builder().id(1L).description("Updated").build());

        ProjetDetailleDTO result = projetDetailleController.updateProjetDetaille(dto);

        assertEquals("Updated", result.getDescription());
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleController.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(
                ProjetDetaille.builder().id(1L).description("Desc").build());

        ProjetDetailleDTO result = projetDetailleController.getProjetDetailleById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllProjetsDetailles() {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(
                ProjetDetaille.builder().id(1L).build(), ProjetDetaille.builder().id(2L).build()));

        assertEquals(2, projetDetailleController.getAllProjetsDetailles().size());
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        when(projetDetailleService.getProjetDetaillesByProjet(5L)).thenReturn(List.of(
                ProjetDetaille.builder().id(1L).build()));

        assertEquals(1, projetDetailleController.getProjetDetaillesByProjet(5L).size());
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 5L)).thenReturn(
                ProjetDetaille.builder().id(1L).description("Desc").build());

        ProjetDetailleDTO result = projetDetailleController.assignProjetDetailleToProjet(1L, 5L);

        assertNotNull(result);
    }
}
