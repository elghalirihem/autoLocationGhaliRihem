package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Contrat;
import java.util.List;

public interface IContratService {
    Contrat creer(Contrat contrat);
    Contrat obtenir(Long id);
    List<Contrat> listerTous();
    Contrat mettreAJour(Contrat contrat);
    void supprimer(Long id);
    Contrat obtenirParId(Long id);
}