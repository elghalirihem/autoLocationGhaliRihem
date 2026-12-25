
package tn.esprit.spring.autolocationghalirihem.ServiceIMPL;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.spring.autolocationghalirihem.mapper.VehiculeMapper;
import tn.esprit.spring.autolocationghalirihem.DTOs.VehiculeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Equipement;
import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutVehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.CategorieVehicule;
import tn.esprit.spring.autolocationghalirihem.Repository.EquipementRepository;
import tn.esprit.spring.autolocationghalirihem.Repository.VehiculeRepository;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final VehiculeMapper vehiculeMapper;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    // ========== CRUD ==========

    @Override
    public Vehicule creer(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule obtenir(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Véhicule introuvable : " + id));
    }

    @Override
    public List<Vehicule> listerTous() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule mettreAJour(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimer(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // ========== Affectation véhicule / équipement ==========

    @Transactional
    @Override
    public Vehicule affecterVehiculeEquipement(Long idv, Long ide) {

        Vehicule v = obtenir(idv);

        Equipement e = equipementRepository.findById(ide)
                .orElseThrow(() ->
                        new EntityNotFoundException("Équipement introuvable : " + ide));

        if (!v.getEquipements().contains(e)) {
            v.getEquipements().add(e);
        }

        return v;
    }

    // ========== Recherches ==========

    // 1. Rechercher par marque
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // 2. Rechercher par catégorie
    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // 3. Catégorie SUV OU BERLINE
    @Override
    public List<Vehicule> rechercherParCategorieOuCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2) {

        return vehiculeRepository.findByCategorieOrCategorie(
                categorie1, categorie2);
    }

    // 4. Marque contenant un mot
    @Override
    public List<Vehicule> rechercherMarqueContenant(String mot) {
        return vehiculeRepository.findByMarqueContaining(mot);
    }

    // 5. Marque commençant par
    @Override
    public List<Vehicule> rechercherMarqueCommencantPar(String prefixe) {
        return vehiculeRepository.findByMarqueStartingWith(prefixe);
    }

    // 6. Marque se terminant par
    @Override
    public List<Vehicule> rechercherMarqueSeTerminantPar(String suffixe) {
        return vehiculeRepository.findByMarqueEndingWith(suffixe);
    }

    // 7. Recherche sans tenir compte de la casse
    @Override
    public List<Vehicule> rechercherParMarqueIgnoreCase(String marque) {
        return vehiculeRepository.findByMarqueIgnoreCase(marque);
    }

    // 8. Rechercher par modèle
    @Override
    public List<Vehicule> rechercherParModele(String modele) {
        return vehiculeRepository.findByModele(modele);
    }

    // 9. Modèle commençant par
    @Override
    public List<Vehicule> rechercherModeleCommencantPar(String prefixe) {
        return vehiculeRepository.findByModeleStartingWith(prefixe);
    }

    // 10. Vérifier l'immatriculation
    @Override
    public boolean existeParImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    // 11. Compter par marque
    @Override
    public long compterParMarque(String marque) {
        return vehiculeRepository.countByMarque(marque);
    }

    // 12. Tarif supérieur à
    @Override
    public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // 13. Tarif inférieur à
    @Override
    public List<Vehicule> rechercherTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    // 14. Tarif supérieur ou égal
    @Override
    public List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // 15. Tarif entre deux valeurs
    @Override
    public List<Vehicule> rechercherTarifEntre(BigDecimal min, BigDecimal max) {
        return vehiculeRepository.findByTarifJournalierBetween(min, max);
    }

    // 16. Trier par tarif croissant
    @Override
    public List<Vehicule> trierTarifCroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierAsc();
    }

    // 17. Trier par tarif décroissant
    @Override
    public List<Vehicule> trierTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // 18. Rechercher une marque et trier par tarif croissant
    @Override
    public List<Vehicule> rechercherMarqueTriee(String marque) {
        return vehiculeRepository.findByMarqueOrderByTarifJournalierAsc(marque);
    }

    // 19. Marque et tarif supérieur
    @Override
    public List<Vehicule> rechercherMarqueEtTarif(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierGreaterThan(marque, tarif);
    }

    // 20. Marque OU modèle
    @Override
    public List<Vehicule> rechercherMarqueOuModele(String marque, String modele) {
        return vehiculeRepository.findByMarqueOrModele(marque, modele);
    }

    // 21. Marque dans une liste
    @Override
    public List<Vehicule> rechercherMarquesDansListe(List<String> marques) {
        return vehiculeRepository.findByMarqueIn(marques);
    }

    // 22. Marque hors d'une liste
    @Override
    public List<Vehicule> rechercherMarquesHorsListe(List<String> marques) {
        return vehiculeRepository.findByMarqueNotIn(marques);
    }

    // 23. Rechercher par statut
    @Override
    public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    // 24. Rechercher par marque ET statut
    @Override
    public List<Vehicule> rechercherParMarqueEtStatut(
            String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    // 25. Véhicules disponibles triés par tarif croissant
    @Override
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(
                StatutVehicule.DISPONIBLE);
    }

    // 26. Véhicules d'une agence
    @Override
    public List<Vehicule> rechercherParAgence(Long idAgence) {
        return vehiculeRepository.findByAgence_IdAgence(idAgence);
    }

    // 27. Véhicules d'une agence située dans une ville
    @Override
    public List<Vehicule> rechercherParVilleAgence(String ville) {
        return vehiculeRepository.findByAgence_Ville(ville);
    }

    // 28. Véhicules d'une agence dont le nom contient un mot
    @Override
    public List<Vehicule> rechercherParNomAgence(String nom) {
        return vehiculeRepository.findByAgence_NomContaining(nom);
    }

    // 29. Véhicules d'une agence et d'une marque
    @Override
    public List<Vehicule> rechercherParAgenceEtMarque(Long idAgence, String marque) {
        return vehiculeRepository.findByAgence_IdAgenceAndMarque(idAgence, marque);
    }

    // 30. Véhicules sans agence
    @Override
    public List<Vehicule> rechercherSansAgence() {
        return vehiculeRepository.findByAgenceIsNull();
    }

    // 31. Véhicules avec agence
    @Override
    public List<Vehicule> rechercherAvecAgence() {
        return vehiculeRepository.findByAgenceIsNotNull();
    }

    // 32. Compter les véhicules d'une agence
    @Override
    public long compterParAgence(Long idAgence) {
        return vehiculeRepository.countByAgence_IdAgence(idAgence);
    }

    // 33. Vérifier si une agence possède des véhicules
    @Override
    public boolean agencePossedeVehicules(Long idAgence) {
        return vehiculeRepository.existsByAgence_IdAgence(idAgence);
    }

    // ========== DTO VEHICULE ==========

    @Override
    public VehiculeDTO obtenirVehiculeDTO(Long id) {
        Vehicule vehicule = obtenir(id);
        return vehiculeMapper.toDTO(vehicule);
    }

    // ========== JPQL SANS DTO ==========

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    // ========== JPQL AVEC DTO ==========

    @Override
    public List<VehiculeDTO> getVehiculesByAgenceDTO(Long idAgence) {
        List<Vehicule> vehicules =
                vehiculeRepository.getVehiculesByAgence(idAgence);

        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }
    //  Marque ET tarif inférieur
    @Override
    public List<Vehicule> rechercherMarqueEtTarifInferieur(
            String marque, BigDecimal tarif) {

        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(
                marque, tarif);
    }

    // Véhicules triés par tarif décroissant
    @Override
    public List<Vehicule> rechercherParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
    //  compter les véhicules par agence
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}
