package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Paiement;
import java.util.List;

public interface IPaiementService {
    Paiement creer(Paiement paiement);
    Paiement obtenir(Long id);
    List<Paiement> listerTous();
    Paiement mettreAJour(Paiement paiement);
    void supprimer(Long id);
    Paiement obtenirParId(Long id);
}