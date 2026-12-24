package tn.esprit.spring.autolocationghalirihem.serviceInterface;

import tn.esprit.spring.autolocationghalirihem.DTOs.VehiculeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;
import tn.esprit.spring.autolocationghalirihem.Entity.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule creer(Vehicule vehicule);

    Vehicule obtenir(Long id);

    List<Vehicule> listerTous();

    Vehicule mettreAJour(Vehicule vehicule);

    void supprimer(Long id);

    Vehicule affecterVehiculeEquipement(Long idv, Long ide);

    // Recherches 1 à 21
    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherMarqueContenant(String mot);
    List<Vehicule> rechercherMarqueCommencantPar(String prefixe);
    List<Vehicule> rechercherMarqueSeTerminantPar(String suffixe);
    List<Vehicule> rechercherParMarqueIgnoreCase(String marque);
    List<Vehicule> rechercherParModele(String modele);
    boolean existeParImmatriculation(String immatriculation);
    long compterParMarque(String marque);
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);

    List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> rechercherTarifEntre(BigDecimal min, BigDecimal max);
    List<Vehicule> trierTarifCroissant();
    List<Vehicule> trierTarifDecroissant();
    List<Vehicule> rechercherMarqueTriee(String marque);
    List<Vehicule> rechercherMarqueEtTarif(String marque, BigDecimal tarif);
    List<Vehicule> rechercherMarqueOuModele(String marque, String modele);
    List<Vehicule> rechercherMarquesDansListe(List<String> marques);
    List<Vehicule> rechercherMarquesHorsListe(List<String> marques);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherDisponibles();

    // Recherches 22 à 29
    List<Vehicule> rechercherParAgence(Long idAgence);
    List<Vehicule> rechercherParVilleAgence(String ville);
    List<Vehicule> rechercherParNomAgence(String nom);
    List<Vehicule> rechercherParAgenceEtMarque(Long idAgence, String marque);
    List<Vehicule> rechercherSansAgence();
    List<Vehicule> rechercherAvecAgence();
    long compterParAgence(Long idAgence);
    boolean agencePossedeVehicules(Long idAgence);

    // ========== DTO ==========
    VehiculeDTO obtenirVehiculeDTO(Long id);

    // ========== JPQL SANS DTO ==========
    List<Vehicule> getVehiculesByAgence(Long idAgence);

    // ========== JPQL AVEC DTO ==========
    List<VehiculeDTO> getVehiculesByAgenceDTO(Long idAgence);
}