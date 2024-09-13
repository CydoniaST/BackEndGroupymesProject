package net.groupymes.gpy.model;

import jakarta.persistence.*;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "empresa")
    private String company;

    @Column(name = "correo", nullable = false, unique = true)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    private User user;

    //Estudiar si almacenar las API key
    //@OneToOne
    //private String fbApiKey; gAnalyticsApiKey;

    public Client() {
    }

    public Client(Long id, String company, String email) {
        this.id = id;
        this.company = company;
        this.email = email;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getEmail() {
        return email;
    }

}
