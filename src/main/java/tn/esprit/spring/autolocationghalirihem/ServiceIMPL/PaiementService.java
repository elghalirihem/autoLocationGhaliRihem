package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.autolocationghalirihem.Entity.Paiement;
import tn.esprit.spring.autolocationghalirihem.Repository.PaiementRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IPaiementService;

import java.util.List;

@Service
@AllArgsConstructor
public class PaiementService implements IPaiementService {

    private final PaiementRepository paiementRepository;

    @Override
    public Paiement creer(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement obtenir(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public Paiement obtenirParId(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public List<Paiement> listerTous() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement mettreAJour(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void supprimer(Long id) {
        paiementRepository.deleteById(id);
    }
}