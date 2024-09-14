package net.groupymes.gpy.controller;

import jakarta.annotation.PostConstruct;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.model.User;
import net.groupymes.gpy.repository.ClientRepository;
import net.groupymes.gpy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @PostConstruct
    public void init() {
        User admin = userRepository.findByUsername("joselu");
        User pringao = userRepository.findByUsername("perro");

        Client joselu = new Client("joselu", "joselu@gmail.com", admin);
        Client perro = new Client("perro", "perrete@perrete.com", pringao);

        clientRepository.save(joselu);
        clientRepository.save(perro);

    }


}
