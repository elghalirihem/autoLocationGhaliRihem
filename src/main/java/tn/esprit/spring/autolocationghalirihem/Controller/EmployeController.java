package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IEmployeService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@Tag(name="gestion employe")
@RestController
@RequestMapping("/employer")
public class EmployeController {

    private final IEmployeService employeService;
    @Operation(description = "cette methode permet d'ajouter")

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

    @PutMapping("/affecterEmployeAgence/{idAgence}/{idEmploye}")
    public Employe affecterEmployeAgence(@PathVariable long idA, @PathVariable long idE) {

        return employeService.affecterEmployeAgence(idA, idE);
    }
}