package net.groupymes.gpy.security;


import jakarta.annotation.PostConstruct;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import net.groupymes.gpy.model.User;
import net.groupymes.gpy.repository.UserRepository;
@Component
public class DataBaseUsersLoader {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initDatabase() {
        // Crear los usuarios
        User admin = new User("joselu", passwordEncoder.encode("mato"), "ADMIN");
        User pringao = new User("perro", passwordEncoder.encode("xanxe"), "USER");

        userRepository.save(admin);
        userRepository.save(pringao);

        // Crear los clientes y asociarlos a los usuarios
        Client joselu = new Client("joselu", "joselu@gmail.com","josete","josetón");
        Client perro = new Client("perro", "perrete@perrete.com","metaPerro","googlePerro");

        admin.setClient(joselu);
        pringao.setClient(perro);

        clientRepository.save(joselu);
        clientRepository.save(perro);

        userRepository.save(admin);
        userRepository.save(pringao);


    }


    //save users in bbdd
    public void saveUser(String username, String password, String roles) {
        User user = new User(username, passwordEncoder.encode(password), roles);
        userRepository.save(user);
    }

}
