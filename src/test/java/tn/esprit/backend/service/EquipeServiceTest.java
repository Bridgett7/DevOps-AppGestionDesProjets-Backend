package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        Equipe e = Equipe.builder().nom("DevOps").specialite("CI/CD").build();
        Equipe saved = Equipe.builder().id(1L).nom("DevOps").specialite("CI/CD").build();
        when(equipeRepository.save(e)).thenReturn(saved);

        assertEquals(1L, equipeService.addEquipe(e).getId());
    }

    @Test
    void testGetEquipeById() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(Equipe.builder().id(1L).nom("DevOps").build()));

        assertNotNull(equipeService.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(List.of(Equipe.builder().id(1L).build()));

        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();
        Entreprise entreprise = Entreprise.builder().id(10L).nom("Esprit").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(10L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any())).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 10L);

        assertEquals(entreprise, result.getEntreprise());
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").projets(new ArrayList<>()).build();
        Projet projet = Projet.builder().id(5L).sujet("Pipeline").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(any())).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 5L);

        assertTrue(result.getProjets().contains(projet));
    }
}
