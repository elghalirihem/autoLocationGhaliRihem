package tn.esprit.spring.autolocationghalirihem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Rechercher par marque
    List<Vehicule> findByMarque(String marque);

    // 2. Marque contenant un mot
    List<Vehicule> findByMarqueContaining(String mot);

    // 3. Marque commençant par
    List<Vehicule> findByMarqueStartingWith(String prefixe);

    // 4. Marque se terminant par
    List<Vehicule> findByMarqueEndingWith(String suffixe);

    // 5. Marque sans tenir compte de la casse
    List<Vehicule> findByMarqueIgnoreCase(String marque);

    // 6. Rechercher par modèle
    List<Vehicule> findByModele(String modele);

    // 7. Vérifier une immatriculation
    boolean existsByImmatriculation(String immatriculation);

    // 8. Compter par marque
    long countByMarque(String marque);

    // 9. Tarif supérieur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 10. Tarif inférieur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 11. Tarif supérieur ou égal
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // 12. Tarif entre deux valeurs
    List<Vehicule> findByTarifJournalierBetween(
            BigDecimal min, BigDecimal max);

    // 13. Tri croissant
    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    // 14. Tri décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // 15. Marque triée par tarif croissant
    List<Vehicule> findByMarqueOrderByTarifJournalierAsc(String marque);

    // 16. Marque et tarif supérieur
    List<Vehicule> findByMarqueAndTarifJournalierGreaterThan(
            String marque, BigDecimal tarif);

    // 17. Marque OU modèle
    List<Vehicule> findByMarqueOrModele(String marque, String modele);

    // 18. Marque dans une liste
    List<Vehicule> findByMarqueIn(List<String> marques);

    // 19. Marque absente d'une liste
    List<Vehicule> findByMarqueNotIn(List<String> marques);

    // 20. Rechercher par statut
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 21. Véhicules par statut triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    // 22. Véhicules d'une agence
    List<Vehicule> findByAgence_IdAgence(Long idAgence);

    // 23. Véhicules d'une agence d'une ville donnée
    List<Vehicule> findByAgence_Ville(String ville);

    // 24. Véhicules d'une agence dont le nom contient un mot
    List<Vehicule> findByAgence_NomContaining(String nom);

    // 25. Véhicules d'une agence et d'une marque
    List<Vehicule> findByAgence_IdAgenceAndMarque(
            Long idAgence, String marque);

    // 26. Véhicules sans agence
    List<Vehicule> findByAgenceIsNull();

    // 27. Véhicules affectés à une agence
    List<Vehicule> findByAgenceIsNotNull();

    // 28. Compter les véhicules d'une agence
    long countByAgence_IdAgence(Long idAgence);

    // 29. Vérifier si une agence possède des véhicules
    boolean existsByAgence_IdAgence(Long idAgence);

    // ========== ATELIER JPQL ==========

    // 30. Afficher les véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}