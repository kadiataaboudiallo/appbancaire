package isep.sn.dbe.banque.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import org.springframework.data.annotation.Id;

@Entity
public class Compte {
    @Id
    private Double solde;
    @ManyToOne
    private Client client;
    @jakarta.persistence.Id
    private Long id;

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
// getters/setters
}
