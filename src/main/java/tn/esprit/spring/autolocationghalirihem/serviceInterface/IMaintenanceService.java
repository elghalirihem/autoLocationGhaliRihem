package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Maintenance;
import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    Maintenance creer(Maintenance maintenance);
    Maintenance obtenir(Long id);
    List<Maintenance> listerTous();
    Maintenance mettreAJour(Maintenance maintenance);
    void supprimer(Long id);
    Maintenance obtenirParId(Long id);
   Maintenance affecterVehiculeMaintenance(Long idv , long ide);
    //  Rechercher les maintenances entre deux dates
    List<Maintenance> rechercherParDateFinEntre(
            LocalDate dateDebut,
            LocalDate dateFin
    );
}
