package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutReservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByStatutAndDateFinBefore(
            StatutReservation statut,
            LocalDate date
    );
}