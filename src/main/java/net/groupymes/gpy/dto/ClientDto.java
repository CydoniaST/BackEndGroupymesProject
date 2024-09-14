package net.groupymes.gpy.dto;

import jakarta.persistence.Column;
import net.groupymes.gpy.model.User;

public class ClientDto {

    private Long id;

    private String company;

    private String email;

    private User user;

    public ClientDto() {
    }

    public ClientDto(Long id, String company, String email, User user) {
        this.id = id;
        this.company = company;
        this.email = email;
        this.user = user;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
