package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille pd = ProjetDetaille.builder().description("Desc").technologie("Java").build();
        ProjetDetaille saved = ProjetDetaille.builder().id(1L).description("Desc").technologie("Java").build();
        when(projetDetailleRepository.save(pd)).thenReturn(saved);

        assertEquals(1L, projetDetailleService.addProjetDetaille(pd).getId());
    }

    @Test
    void testGetProjetDetailleById() {
        when(projetDetailleRepository.findById(1L)).thenReturn(
                Optional.of(ProjetDetaille.builder().id(1L).description("Desc").build()));

        assertNotNull(projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void testGetAllProjetsDetailles() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(
                ProjetDetaille.builder().id(1L).build(),
                ProjetDetaille.builder().id(2L).build()
        ));

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("Desc").build();
        Projet projet = Projet.builder().id(5L).sujet("Pipeline").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(any())).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 5L);

        assertEquals(projet, result.getProjet());
    }
}
