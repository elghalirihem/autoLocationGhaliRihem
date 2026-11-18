package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;
import tn.esprit.spring.autolocationghalirihem.Repository.AgenceRepository;
import tn.esprit.spring.autolocationghalirihem.Repository.EmployeRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IEmployeService;

import java.util.List;
@Service
@AllArgsConstructor


public class EmployeService implements IEmployeService {
    private final AgenceRepository agenceRepository;
    EmployeRepository employeRepository ;
    @Override
    public Employe creer(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe obtenir(Long id) {
        return employeRepository.findById(id).orElse( null);
    }

    @Override
    public List<Employe> listerTous() {
        return employeRepository.findAll();
    }

    @Override
    public Employe mettreAJour(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void supprimer(Long id) {
        employeRepository.deleteById(id);

    }

    @Override
    public Employe obtenirParId(Long id) {
        return employeRepository.findById(id).orElse(null);
    }
    @Transactional
    @Override
    public  Employe affecterEmployeAgence ( long idA , long idE ) {
        Agence a =  agenceRepository.findById(idE).orElse( null);
        Employe e = employeRepository.findById(idE).orElse(null);
        assert e != null;
        e.setAgence(a);
        return employeRepository.save(e);
    }
}
