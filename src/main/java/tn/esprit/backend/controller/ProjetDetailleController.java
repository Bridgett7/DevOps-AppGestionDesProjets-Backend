package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin("*")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.addProjetDetaille(dto.toEntity()));
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.updateProjetDetaille(dto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream()
                .map(ProjetDetailleDTO::fromEntity)
                .toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream()
                .map(ProjetDetailleDTO::fromEntity)
                .toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}
