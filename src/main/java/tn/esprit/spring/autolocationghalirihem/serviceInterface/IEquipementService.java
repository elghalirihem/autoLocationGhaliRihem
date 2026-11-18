package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Equipement;
import java.util.List;

public interface IEquipementService {
    Equipement creer(Equipement equipement);
    Equipement obtenir(Long id);
    List<Equipement> listerTous();
    Equipement mettreAJour(Equipement equipement);
    void supprimer(Long id);
    Equipement obtenirParId(Long id);
}