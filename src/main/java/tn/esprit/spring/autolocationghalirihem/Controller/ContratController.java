package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Contrat;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IContratService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion contrat")
@RestController
@RequestMapping("/contrat")
public class ContratController {

    private final IContratService contratService;

    @Operation(description = "cette methode permet d'ajouter un contrat")
    @PostMapping("/add")
    public Contrat creer(@RequestBody Contrat contrat) {
        return contratService.creer(contrat);
    }

    @Operation(description = "cette methode permet d'obtenir un contrat par id")
    @GetMapping("/get/{id}")
    public Contrat obtenirParId(@PathVariable Long id) {
        return contratService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister tous les contrats")
    @GetMapping("/all")
    public List<Contrat> listerTous() {
        return contratService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier un contrat")
    @PutMapping("/update")
    public Contrat mettreAJour(@RequestBody Contrat contrat) {
        return contratService.mettreAJour(contrat);
    }

    @Operation(description = "cette methode permet de supprimer un contrat")
    @DeleteMapping("/deleteContrat/{id}")
    public void supprimer(@PathVariable Long id) {
        contratService.supprimer(id);
    }
}