package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.DTOs.EmployeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;

import java.util.List;

public interface IEmployeService {
    Employe creer(Employe employe);
    Employe obtenir(Long id);
    List<Employe> listerTous();
    Employe mettreAJour(Employe emplote);
    void supprimer(Long id);


    Employe obtenirParId(Long id);
    Employe affecterEmployeAgence (long idA , long idE);
    EmployeDTO obtenirEmployeDTO(Long id);
}
