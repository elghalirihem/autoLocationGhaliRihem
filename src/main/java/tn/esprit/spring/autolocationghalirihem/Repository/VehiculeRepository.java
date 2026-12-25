
package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutVehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Rechercher par marque
    List<Vehicule> findByMarque(String marque);

    // 2. Rechercher par catégorie
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2);

    // 3. Marque contenant un mot
    List<Vehicule> findByMarqueContaining(String mot);

    // 4. Marque commençant par
    List<Vehicule> findByMarqueStartingWith(String prefixe);

    // 5. Marque se terminant par
    List<Vehicule> findByMarqueEndingWith(String suffixe);

    // 6. Marque sans tenir compte de la casse
    List<Vehicule> findByMarqueIgnoreCase(String marque);

    // 7. Rechercher par modèle
    List<Vehicule> findByModele(String modele);

    // 8. Vérifier une immatriculation
    boolean existsByImmatriculation(String immatriculation);

    // 9. Compter par marque
    long countByMarque(String marque);

    // 10. Tarif supérieur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 11. Tarif inférieur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 12. Tarif supérieur ou égal
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // 13. Tarif entre deux valeurs
    List<Vehicule> findByTarifJournalierBetween(
            BigDecimal min, BigDecimal max);

    // 14. Tri croissant
    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    // 15. Tri décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // 16. Marque triée par tarif croissant
    List<Vehicule> findByMarqueOrderByTarifJournalierAsc(String marque);

    // 17. Marque et tarif supérieur
    List<Vehicule> findByMarqueAndTarifJournalierGreaterThan(
            String marque, BigDecimal tarif);

    // Marque ET tarif inférieur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque, BigDecimal tarif);

    // 18. Marque OU modèle
    List<Vehicule> findByMarqueOrModele(String marque, String modele);

    // 19. Marque dans une liste
    List<Vehicule> findByMarqueIn(List<String> marques);

    // 20. Marque absente d'une liste
    List<Vehicule> findByMarqueNotIn(List<String> marques);

    // 21. Rechercher par statut
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 22. Véhicules par statut triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    // 23. Véhicules d'une agence
    List<Vehicule> findByAgence_IdAgence(Long idAgence);

    // 24. Véhicules d'une agence d'une ville donnée
    List<Vehicule> findByAgence_Ville(String ville);

    // 25. Véhicules d'une agence dont le nom contient un mot
    List<Vehicule> findByAgence_NomContaining(String nom);

    // 26. Véhicules d'une agence et d'une marque
    List<Vehicule> findByAgence_IdAgenceAndMarque(
            Long idAgence, String marque);

    // 27. Véhicules sans agence
    List<Vehicule> findByAgenceIsNull();

    // 28. Véhicules affectés à une agence
    List<Vehicule> findByAgenceIsNotNull();

    // 29. Compter les véhicules d'une agence
    long countByAgence_IdAgence(Long idAgence);

    // 30. Vérifier si une agence possède des véhicules
    boolean existsByAgence_IdAgence(Long idAgence);

    // ========== ATELIER JPQL ==========

    // Afficher les véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    List<Vehicule> findByModeleStartingWith(String prefixe);

    // 31. Rechercher par marque ET statut
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);
    // Compter le nombre de véhicules de chaque agence
    @Query("SELECT v.agence.idAgence, COUNT(v) FROM Vehicule v GROUP BY v.agence.idAgence")
    List<Object[]> countVehiculesByAgence();
}
