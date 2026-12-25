package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Client;
import tn.esprit.spring.autolocationghalirihem.Entity.Reservation;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IReservationService;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IClientService;
import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion reservation")
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;
    private final IClientService iClientService;

    @Operation(description = "cette methode permet d'ajouter une reservation")
    @PostMapping("/add")
    public Reservation creer(@RequestBody Reservation reservation) {
        return reservationService.creer(reservation);
    }

    @Operation(description = "cette methode permet d'obtenir une reservation par id")
    @GetMapping("/get/{id}")
    public Reservation obtenirParId(@PathVariable Long id) {
        return reservationService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister toutes les reservations")
    @GetMapping("/all")
    public List<Reservation> listerTous() {
        return reservationService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier une reservation")
    @PutMapping("/update")
    public Reservation mettreAJour(@RequestBody Reservation reservation) {
        return reservationService.mettreAJour(reservation);
    }

    @Operation(description = "cette methode permet de supprimer une reservation")
    @DeleteMapping("/deleteReservation/{id}")
    public void supprimer(@PathVariable Long id) {
        reservationService.supprimer(id);
    }
    @Operation(description = "Cette méthode permet d'ajouter des réservations à un client")
    @PostMapping("/ajouterReservation")
    public Client ajouterReservation(@RequestBody Client client) {
        return iClientService.AjouterClientReservation(client);
    }
    //  Rechercher les réservations dont la date de début est après une date
    @Operation(description = "Rechercher les reservations par date de debut apres une date donnee")
    @GetMapping("/date-debut/apres")
    public List<Reservation> rechercherParDateDebutApres(
            @RequestParam LocalDate date) {
        return reservationService.rechercherParDateDebutApres(date);
    }
    //  Rechercher les réservations dont la date de fin est avant une date
    @Operation(description = "Rechercher les reservations par date de fin avant une date donnee")
    @GetMapping("/date-fin/avant")
    public List<Reservation> rechercherParDateFinAvant(
            @RequestParam LocalDate date) {
        return reservationService.rechercherParDateFinAvant(date);
    }
    //  JPQL
    @Operation(description = "Afficher les réservations effectuées par un client")
    @GetMapping("/client/{idClient}")
    public List<Reservation> getReservationsByClient(
            @PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(description = "Compter le nombre de réservations effectuées par chaque client")
    @GetMapping("/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}