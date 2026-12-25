
package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation creer(Reservation reservation);

    Reservation obtenir(Long id);

    List<Reservation> listerTous();

    Reservation mettreAJour(Reservation reservation);

    void supprimer(Long id);

    Reservation obtenirParId(Long id);

    //Keywords

    List<Reservation> rechercherParDateDebutApres(LocalDate date);

    List<Reservation> rechercherParDateFinAvant(LocalDate date);

    //  JPQL

    List<Reservation> getReservationsByClient(Long idClient);

    List<Object[]> countReservationsByClient();
}
