package tn.esprit.spring.autolocationghalirihem.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.spring.autolocationghalirihem.DTOs.EmployeDTO;
import tn.esprit.spring.autolocationghalirihem.Entity.Employe;

@Component
public class EmployeMapper {

    public EmployeDTO toDTO(Employe employe) {

        EmployeDTO dto = new EmployeDTO();

        dto.setNom(employe.getNom());
        dto.setPrenom(employe.getPrenom());

        return dto;
    }
}