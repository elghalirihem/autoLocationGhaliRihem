package tn.esprit.spring.autolocationghalirihem.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;

public interface EmployeRepository  extends JpaRepository<Employe, Long> {
}
