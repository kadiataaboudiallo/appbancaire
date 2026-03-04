package isep.sn.dbe.banque.Securite;

import isep.sn.dbe.banque.Entites.Client;
import isep.sn.dbe.banque.Repositories.ClientRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final ClientRepository clientRepository;

    public UserDetailsServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Client client = clientRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Client non trouvé : " + username));

        return new org.springframework.security.core.userdetails.User(
                client.getUsername(),
                client.getPassword(),
                client.getRoles().stream()
                        .map((Object role) -> new SimpleGrantedAuthority((String) role))
                        .collect(Collectors.toList())
        );
    }
}
