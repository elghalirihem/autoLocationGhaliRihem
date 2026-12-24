package tn.esprit.spring.autolocationghalirihem.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.spring.autolocationghalirihem.DTOs.VehiculeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Vehicule;

@Component
public class VehiculeMapper {

    public VehiculeDTO toDTO(Vehicule vehicule) {

        VehiculeDTO dto = new VehiculeDTO();

        dto.setMarque(vehicule.getMarque());
        dto.setModele(vehicule.getModele());

        return dto;
    }
}