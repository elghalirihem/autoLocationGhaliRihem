
package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;

import java.util.List;

public interface IAgenceService {

    Agence creer(Agence agence);

    Agence obtenir(Long id);

    List<Agence> listerTous();

    Agence mettreAJour(Agence agence);

    void supprimer(Long id);

    Agence obtenirParId(Long id);

    //Rechercher les agences par ville
    List<Agence> rechercherParVille(String ville);
    List<Agence> rechercherNomSeTerminantPar(String suffixe);
}
