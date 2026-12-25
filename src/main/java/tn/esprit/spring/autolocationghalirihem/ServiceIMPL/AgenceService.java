
package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Repository.AgenceRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IAgenceService;

import java.util.List;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Agence creer(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence obtenir(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public Agence obtenirParId(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> listerTous() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence mettreAJour(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void supprimer(Long id) {
        agenceRepository.deleteById(id);
    }


    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }
    @Override
    public List<Agence> rechercherNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWith(suffixe);
    }
}
