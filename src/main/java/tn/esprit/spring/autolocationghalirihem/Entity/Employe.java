package tn.esprit.spring.autolocationghalirihem.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idEmploye;


        private String nom;

        private String prenom;

        @Enumerated(EnumType.STRING)

        private RoleEmploye role;
@JsonIgnore
        @ManyToOne(fetch = FetchType.LAZY)
        private Agence agence;
}