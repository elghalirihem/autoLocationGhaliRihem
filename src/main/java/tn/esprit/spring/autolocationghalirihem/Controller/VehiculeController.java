package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.autolocationghalirihem.DTOs.VehiculeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion vehicule")
@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(description = "cette methode permet d'ajouter un vehicule")
    @PostMapping("/add")
    public Vehicule creer(@RequestBody Vehicule vehicule) {
        return vehiculeService.creer(vehicule);
    }

    @Operation(description = "cette methode permet d'obtenir un vehicule par id")
    @GetMapping("/get/{id}")
    public Vehicule obtenir(@PathVariable Long id) {
        return vehiculeService.obtenir(id);
    }

    @Operation(description = "cette methode permet de lister tous les vehicules")
    @GetMapping("/all")
    public List<Vehicule> listerTous() {
        return vehiculeService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier un vehicule")
    @PutMapping("/update")
    public Vehicule mettreAJour(@RequestBody Vehicule vehicule) {
        return vehiculeService.mettreAJour(vehicule);
    }

    @Operation(description = "cette methode permet de supprimer un vehicule")
    @DeleteMapping("/deleteVehicule/{id}")
    public void supprimer(@PathVariable Long id) {
        vehiculeService.supprimer(id);
    }

    @Operation(description = "cette methode permet d'affecter un equipement a un vehicule")
    @PutMapping("/affecterVehiculeEquipement/{idv}/{ide}")
    public Vehicule affecterVehiculeEquipement(
            @PathVariable Long idv,
            @PathVariable Long ide) {

        return vehiculeService.affecterVehiculeEquipement(idv, ide);
    }

    // ===== Recherches =====

    @Operation(description = "Rechercher les vehicules d'une marque")
    @GetMapping("/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(description = "Rechercher les vehicules dont la marque contient un mot")
    @GetMapping("/marque/contient")
    public List<Vehicule> marqueContient(@RequestParam String mot) {
        return vehiculeService.rechercherMarqueContenant(mot);
    }

    @Operation(description = "Rechercher les vehicules dont la marque commence par une valeur")
    @GetMapping("/marque/commence")
    public List<Vehicule> marqueCommence(@RequestParam String prefixe) {
        return vehiculeService.rechercherMarqueCommencantPar(prefixe);
    }

    @Operation(description = "Rechercher les vehicules dont la marque se termine par une valeur")
    @GetMapping("/marque/termine")
    public List<Vehicule> marqueTermine(@RequestParam String suffixe) {
        return vehiculeService.rechercherMarqueSeTerminantPar(suffixe);
    }

    @Operation(description = "Rechercher les vehicules par marque sans tenir compte de la casse")
    @GetMapping("/marque/ignorecase")
    public List<Vehicule> marqueIgnoreCase(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueIgnoreCase(marque);
    }

    @Operation(description = "Rechercher les vehicules par modele")
    @GetMapping("/modele")
    public List<Vehicule> parModele(@RequestParam String modele) {
        return vehiculeService.rechercherParModele(modele);
    }

    @Operation(description = "Verifier si un vehicule existe avec une immatriculation donnee")
    @GetMapping("/existe")
    public boolean existe(@RequestParam String immatriculation) {
        return vehiculeService.existeParImmatriculation(immatriculation);
    }

    @Operation(description = "Compter les vehicules d'une marque")
    @GetMapping("/marque/count")
    public long compter(@RequestParam String marque) {
        return vehiculeService.compterParMarque(marque);
    }

    @Operation(description = "Vehicules dont le tarif est superieur a une valeur")
    @GetMapping("/tarif/superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    @Operation(description = "Vehicules dont le tarif est inferieur a une valeur")
    @GetMapping("/tarif/inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieur(tarif);
    }

    // ========== DTO VEHICULE ==========

    @Operation(description = "Cette methode permet de recuperer un vehicule avec DTO")
    @GetMapping("/dto/{id}")
    public VehiculeDTO obtenirVehiculeDTO(@PathVariable Long id) {
        return vehiculeService.obtenirVehiculeDTO(id);
    }

    // ========== JPQL SANS DTO ==========

    @Operation(description = "Afficher les véhicules appartenant à une agence donnée")
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    // ========== JPQL AVEC DTO ==========

    @Operation(description = "Afficher les véhicules d'une agence avec DTO")
    @GetMapping("/agence/dto/{idAgence}")
    public List<VehiculeDTO> getVehiculesByAgenceDTO(
            @PathVariable Long idAgence) {

        return vehiculeService.getVehiculesByAgenceDTO(idAgence);
    }
}