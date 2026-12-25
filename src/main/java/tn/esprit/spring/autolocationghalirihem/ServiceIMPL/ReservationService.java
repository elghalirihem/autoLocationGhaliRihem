
package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutReservation;
import tn.esprit.spring.autolocationghalirihem.Repository.ReservationRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IReservationService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    public Reservation creer(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation obtenir(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation obtenirParId(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> rechercherParDateDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> listerTous() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation mettreAJour(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimer(Long id) {
        reservationRepository.deleteById(id);
    }

    // Tâche automatique : chaque jour à minuit
    @Scheduled(cron = "0 * * * * * " )
    @Transactional
    public void terminerReservationsExpirees() {


        List<Reservation> reservations =
                reservationRepository.findByStatutAndDateFinBefore(
                        StatutReservation.CONFIRMEE,
                        LocalDate.now()
                );

        for (Reservation reservation : reservations) {
            reservation.setStatut(StatutReservation.TERMINEE);
        }

        reservationRepository.saveAll(reservations);

        System.out.println("Nombre de réservations terminées : "
                + reservations.size());
    }
    //  Rechercher les réservations par date de fin avant une date
    @Override
    public List<Reservation> rechercherParDateFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
    // JPQL
    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }
}
