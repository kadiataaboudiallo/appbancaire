package isep.sn.dbe.banque.Controleur;

import isep.sn.dbe.banque.Entites.Client;
import isep.sn.dbe.banque.Entites.Compte;
import isep.sn.dbe.banque.Repositories.ClientRepository;
import isep.sn.dbe.banque.Repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class BanqueController {
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private CompteRepository compteRepository;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/client")
    public ResponseEntity<?> getClient(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        }

        String username = auth.getName();
        // suite du traitement
        return ResponseEntity.ok("Bienvenue " + username);
    }


    @GetMapping("/solde")
    public ResponseEntity<Double> getSolde(Authentication auth) {
        Client client = clientRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        List<Compte> comptes = compteRepository.findByClientId(client.getId());
        double soldeTotal = comptes.stream().mapToDouble(Compte::getSolde).sum();
        return ResponseEntity.ok(soldeTotal);
    }

    @PostMapping("/create")
    public ResponseEntity<Compte> creerCompte(Authentication auth) {
        Client client = clientRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Compte compte = new Compte();
        compte.setSolde(0.0);
        compte.setClient(client);
        compteRepository.save(compte);
        return ResponseEntity.ok(compte);
    }

    @PostMapping("/transfert")
    public ResponseEntity<String> transfert(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam Double montant, Authentication auth) {
        Compte from = compteRepository.findById(fromId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Compte to = compteRepository.findById(toId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (from.getSolde() < montant)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant");
        from.setSolde(from.getSolde() - montant);
        to.setSolde(to.getSolde() + montant);
        compteRepository.save(from);
        compteRepository.save(to);
        return ResponseEntity.ok("Transfert réussi");
    }
}

