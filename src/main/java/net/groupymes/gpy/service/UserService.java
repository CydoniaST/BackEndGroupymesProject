package net.groupymes.gpy.service;

import net.groupymes.gpy.model.User;
import net.groupymes.gpy.repository.UserRepository;
import net.groupymes.gpy.security.jwt.Token;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<User> findAll() { return userRepository.findAll();}

    public User findByUsername(String username){
        return userRepository.findByUsername(username);
    }
}
