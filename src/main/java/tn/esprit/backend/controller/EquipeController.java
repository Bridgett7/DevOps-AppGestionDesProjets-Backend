package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin("*")
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO dto) {
        return EquipeDTO.fromEntity(equipeService.addEquipe(dto.toEntity()));
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO dto) {
        return EquipeDTO.fromEntity(equipeService.updateEquipe(dto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return EquipeDTO.fromEntity(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes().stream()
                .map(EquipeDTO::fromEntity)
                .toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream()
                .map(EquipeDTO::fromEntity)
                .toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return EquipeDTO.fromEntity(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return EquipeDTO.fromEntity(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}
