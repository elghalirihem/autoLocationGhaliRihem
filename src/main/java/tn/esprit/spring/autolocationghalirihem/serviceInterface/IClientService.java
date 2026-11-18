package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Client;

import java.util.List;

public interface IClientService {
    Client creer(Client client);
    Client obtenir(Long id);
    Client obtenirParId(Long id);
    List<Client> listerTous();
    Client mettreAJour(Client client);
    void supprimer(Long id);
    Client AjouterClientReservation(Client client);
}