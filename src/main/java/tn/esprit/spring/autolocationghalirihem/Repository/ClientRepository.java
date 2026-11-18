
package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.autolocationghalirihem.Entity.Client;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    List<Client> findByNomAndPrenom(String nom, String prenom);

}
