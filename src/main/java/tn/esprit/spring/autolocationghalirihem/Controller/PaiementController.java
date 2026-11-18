package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Paiement;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IPaiementService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion paiement")
@RestController
@RequestMapping("/paiement")
public class PaiementController {

    private final IPaiementService paiementService;

    @Operation(description = "cette methode permet d'ajouter un paiement")
    @PostMapping("/add")
    public Paiement creer(@RequestBody Paiement paiement) {
        return paiementService.creer(paiement);
    }

    @Operation(description = "cette methode permet d'obtenir un paiement par id")
    @GetMapping("/get/{id}")
    public Paiement obtenirParId(@PathVariable Long id) {
        return paiementService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister tous les paiements")
    @GetMapping("/all")
    public List<Paiement> listerTous() {
        return paiementService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier un paiement")
    @PutMapping("/update")
    public Paiement mettreAJour(@RequestBody Paiement paiement) {
        return paiementService.mettreAJour(paiement);
    }

    @Operation(description = "cette methode permet de supprimer un paiement")
    @DeleteMapping("/deletePaiement/{id}")
    public void supprimer(@PathVariable Long id) {
        paiementService.supprimer(id);
    }
}