package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Equipement;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IEquipementService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion equipement")
@RestController
@RequestMapping("/equipement")
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(description = "cette methode permet d'ajouter un equipement")
    @PostMapping("/add")
    public Equipement creer(@RequestBody Equipement equipement) {
        return equipementService.creer(equipement);
    }

    @Operation(description = "cette methode permet d'obtenir un equipement par id")
    @GetMapping("/get/{id}")
    public Equipement obtenirParId(@PathVariable Long id) {
        return equipementService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister tous les equipements")
    @GetMapping("/all")
    public List<Equipement> listerTous() {
        return equipementService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier un equipement")
    @PutMapping("/update")
    public Equipement mettreAJour(@RequestBody Equipement equipement) {
        return equipementService.mettreAJour(equipement);
    }

    @Operation(description = "cette methode permet de supprimer un equipement")
    @DeleteMapping("/deleteEquipement/{id}")
    public void supprimer(@PathVariable Long id) {
        equipementService.supprimer(id);
    }
}