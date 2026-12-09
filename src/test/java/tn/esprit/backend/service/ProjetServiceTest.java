package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        Projet p = Projet.builder().sujet("CI/CD").build();
        Projet saved = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.save(p)).thenReturn(saved);

        Projet result = projetService.addProjet(p);

        assertEquals(1L, result.getId());
        verify(projetRepository).save(p);
    }

    @Test
    void testGetProjetById() {
        Projet p = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        assertNotNull(projetService.getProjetById(1L));
    }

    @Test
    void testGetAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(
                Projet.builder().id(1L).build(),
                Projet.builder().id(2L).build()
        ));

        assertEquals(2, projetService.getAllProjets().size());
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}
