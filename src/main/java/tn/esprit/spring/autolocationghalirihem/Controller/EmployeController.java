
package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.autolocationghalirihem.DTOs.EmployeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IEmployeService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion employe")
@RestController
@RequestMapping("/employer")
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(description = "Cette méthode permet d'ajouter un employé")
    @PostMapping("/add")
    public Employe creer(@RequestBody Employe employee) {
        return employeService.creer(employee);
    }

    @GetMapping("/get/{id}")
    public Employe obtenirParId(@PathVariable Long id) {
        return employeService.obtenirParId(id);
    }

    @GetMapping("/all")
    public List<Employe> listerTous() {
        return employeService.listerTous();
    }

    @PutMapping("/update")
    public Employe mettreAJour(@RequestBody Employe employe) {
        return employeService.mettreAJour(employe);
    }

    @DeleteMapping("/deleteEmployer/{id}")
    public void supprimer(@PathVariable Long id) {
        employeService.supprimer(id);
    }

    @PutMapping("/affecterEmployeAgence/{idA}/{idE}")
    public Employe affecterEmployeAgence(
            @PathVariable("idA") long idA,
            @PathVariable("idE") long idE) {

        return employeService.affecterEmployeAgence(idA, idE);
    }

    // Nouvelle méthode : récupérer un employé sous forme de DTO
    @Operation(description = "Cette méthode permet de récupérer un employé avec DTO")
    @GetMapping("/dto/{id}")
    public EmployeDTO obtenirEmployeDTO(@PathVariable Long id) {
        return employeService.obtenirEmployeDTO(id);
    }
}
