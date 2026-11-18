package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IAgenceService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion agence")
@RestController
@RequestMapping("/agence")
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(description = "cette methode permet d'ajouter une agence")
    @PostMapping("/add")
    public Agence creer(@RequestBody Agence agence) {
        return agenceService.creer(agence);
    }

    @Operation(description = "cette methode permet d'obtenir une agence par id")
    @GetMapping("/get/{id}")
    public Agence obtenirParId(@PathVariable Long id) {
        return agenceService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister toutes les agences")
    @GetMapping("/all")
    public List<Agence> listerTous() {
        return agenceService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier une agence")
    @PutMapping("/update")
    public Agence mettreAJour(@RequestBody Agence agence) {
        return agenceService.mettreAJour(agence);
    }

    @Operation(description = "cette methode permet de supprimer une agence")
    @DeleteMapping("/deleteAgence/{id}")
    public void supprimer(@PathVariable Long id) {
        agenceService.supprimer(id);
    }
}