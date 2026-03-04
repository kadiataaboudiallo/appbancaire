package isep.sn.dbe.banque.Repositories;


import isep.sn.dbe.banque.Entites.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    List<Compte> findByClientId(Long clientId);
}
