package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.autolocationghalirihem.Entity.Equipement;
import tn.esprit.spring.autolocationghalirihem.Repository.EquipementRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IEquipementService;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipementService implements IEquipementService {

    private final EquipementRepository equipementRepository;

    @Override
    public Equipement creer(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement obtenir(Long id) {
        return equipementRepository.findById(id).orElse(null);
    }

    @Override
    public Equipement obtenirParId(Long id) {
        return equipementRepository.findById(id).orElse(null);
    }

    @Override
    public List<Equipement> listerTous() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement mettreAJour(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public void supprimer(Long id) {
        equipementRepository.deleteById(id);
    }
}