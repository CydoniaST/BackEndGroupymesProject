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

    @PostConstruct    //two user default
    private void initDatabase() {
        // add user in bbdd
        userRepository.save(new User("joselu", passwordEncoder.encode("mato"), "ADMIN"));
        userRepository.save(new User("perro", passwordEncoder.encode("xanxe"), "USER"));

        /*User admin = userRepository.findByUsername("joselu");
        User pringao = userRepository.findByUsername("perro");

        Client joselu = new Client("joselu", "joselu@gmail.com", admin);
        Client perro = new Client("perro", "perrete@perrete.com", pringao);

        clientRepository.save(joselu);
        clientRepository.save(perro);*/
    }


    //save users in bbdd
    public void saveUser(String username, String password, String roles) {
        User user = new User(username, passwordEncoder.encode(password), roles);
        userRepository.save(user);
    }

}
