package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.autolocationghalirihem.Entity.Client;
import tn.esprit.spring.autolocationghalirihem.Repository.ClientRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IClientService;
import java.util.List;

@Service
@AllArgsConstructor
public class ClientService implements IClientService {

    private final ClientRepository clientRepository;

    @Override
    public Client creer(Client client) { return clientRepository.save(client); }

    @Override
    public Client obtenir(Long id) { return clientRepository.findById(id).orElse(null); }

    @Override
    public List<Client> listerTous() { return clientRepository.findAll(); }

    @Override
    public Client mettreAJour(Client client) { return clientRepository.save(client); }

    @Override
    public void supprimer(Long id) { clientRepository.deleteById(id); }

    @Override
    public Client obtenirParId(Long id) {
        return null;
    }

    @Override
    public Client AjouterClientReservation(Client client) {
        return null;
    }
}