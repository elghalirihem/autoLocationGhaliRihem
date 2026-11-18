package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Agence;
import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation creer(Reservation reservation);
    Reservation obtenir(Long id);
    List<Reservation> listerTous();
    Reservation mettreAJour(Reservation reservation);
    void supprimer(Long id);
    Reservation obtenirParId(Long id);
}