
package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    //  Rechercher les agences par ville
    List<Agence> findByVille(String ville);
    List<Agence> findByNomEndingWith(String suffixe);
}
