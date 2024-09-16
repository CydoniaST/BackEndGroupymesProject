package net.groupymes.gpy.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "empresa")
    private String company;

    @Column(name = "correo", nullable = false, unique = true)
    private String email;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")  //Esto crea la columna user_id en Client
    private User user;

    //Estudiar si almacenar las API key
    //@OneToOne
    //private String fbApiKey; gAnalyticsApiKey;

    public Client(Long id, String company, String email, User user) {
        this.id = id;
        this.company = company;
        this.email = email;
        this.user = user;
    }

    public Client(String company, String email, User user){
        this.company = company;
        this.email = email;
        this.user = user;
    }

}
