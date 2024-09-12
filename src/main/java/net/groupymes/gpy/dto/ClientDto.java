package net.groupymes.gpy.dto;

import jakarta.persistence.Column;

public class ClientDto {

    private Long id;

    private String company;

    private String email;

    public ClientDto() {
    }

    public ClientDto(Long id, String company, String email) {
        this.id = id;
        this.company = company;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
