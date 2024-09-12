package net.groupymes.gpy.service;

import net.groupymes.gpy.dto.ClientDto;

import java.util.List;

public interface ClientService {
    ClientDto createClient(ClientDto clientDto);

    ClientDto getClientById(Long clientId);

    List<ClientDto> getAllClients();

    void deleteClient(Long clientId);

    ClientDto updateClient(Long clientId, ClientDto clientDto);
}
