package net.groupymes.gpy.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "empresa")
    private String company;

    @Column(name = "correo", nullable = false, unique = true)
    private String email;


    @Column(name = "metaAPIKey")
    private String metaKey;


    @Column(name = "googleAPIKey")
    private String g4Key;

    public Client(String company, String email, String metaKey, String g4Key) {
        this.company = company;
        this.email = email;
        this.metaKey = metaKey;
        this.g4Key = g4Key;
    }


}
