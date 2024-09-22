package net.groupymes.gpy.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import net.groupymes.gpy.model.Client;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Client findClientByEmail(String email);

}
