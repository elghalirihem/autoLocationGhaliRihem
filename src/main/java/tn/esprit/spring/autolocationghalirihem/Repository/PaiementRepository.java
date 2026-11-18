package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}