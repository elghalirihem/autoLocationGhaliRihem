package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}