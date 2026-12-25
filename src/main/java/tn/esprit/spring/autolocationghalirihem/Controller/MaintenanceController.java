package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.autolocationghalirihem.Entity.Maintenance;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    // Rechercher les maintenances entre deux dates
    @Operation(description = "Rechercher les maintenances par date de fin entre deux dates")
    @GetMapping("/date-fin/entre")
    public List<Maintenance> rechercherParDateFinEntre(
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {

        return maintenanceService.rechercherParDateFinEntre(
                dateDebut, dateFin);
    }
}