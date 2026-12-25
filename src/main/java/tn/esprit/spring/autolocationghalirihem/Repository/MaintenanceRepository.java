package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Maintenance;
import java.time.LocalDate;
import java.util.List;
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    //  Rechercher les maintenances entre deux dates
    List<Maintenance> findByDateFinBetween(
            LocalDate dateDebut,
            LocalDate dateFin
    );
}