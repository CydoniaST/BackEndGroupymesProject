package net.groupymes.gpy.model;


import jakarta.persistence.*;

import java.util.List;
import lombok.*;
import net.groupymes.gpy.security.jwt.Token;

@Entity
public class User {

    //Getter and setter implements by LOMBOK
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Getter
    @Setter
    private String username;

    @Getter
    @Setter
    private String encodedPassword;

    @Getter
    @Setter
    private String userToken;

    @Getter
    @Setter
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> roles;

    @Getter
    @Setter
    @OneToOne  //Esto indica que User es el lado inverso
    private Client client;

    public User() {
    }


    public User(String username, String encodedPassword, String... roles) {
        this.username = username;
        this.encodedPassword = encodedPassword;
        this.roles = List.of(roles);
    }

    public User(Long id){
        this.id = id;
    }

    public static Object builder() {

        throw new UnsupportedOperationException("Unimplemented method 'builder'");
    }

}
