package tn.esprit.spring.autolocationghalirihem.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.autolocationghalirihem.Entity.Client;
import tn.esprit.spring.autolocationghalirihem.serviceInterface.IClientService;

import java.util.List;

@AllArgsConstructor
@Tag(name = "gestion client")
@RestController
@RequestMapping("/client")
public class ClientController {

    private final IClientService clientService;

    @Operation(description = "cette methode permet d'ajouter un client")
    @PostMapping("/add")
    public Client creer(@RequestBody Client client) {
        return clientService.creer(client);
    }

    @Operation(description = "cette methode permet d'obtenir un client par id")
    @GetMapping("/get/{id}")
    public Client obtenirParId(@PathVariable Long id) {
        return clientService.obtenirParId(id);
    }

    @Operation(description = "cette methode permet de lister tous les clients")
    @GetMapping("/all")
    public List<Client> listerTous() {
        return clientService.listerTous();
    }

    @Operation(description = "cette methode permet de modifier un client")
    @PutMapping("/update")
    public Client mettreAJour(@RequestBody Client client) {
        return clientService.mettreAJour(client);
    }

    @Operation(description = "cette methode permet de supprimer un client")
    @DeleteMapping("/deleteClient/{id}")
    public void supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
    }
}