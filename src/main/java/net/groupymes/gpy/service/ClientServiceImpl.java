package net.groupymes.gpy.service;

import net.groupymes.gpy.dto.ClientDto;
import net.groupymes.gpy.exception.CustomException;
import net.groupymes.gpy.exception.ResourceNotFoundException;
import net.groupymes.gpy.mapper.ClientMapper;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.repository.ClientRepository;
import net.groupymes.gpy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private final ClientRepository clientRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public ClientDto createClient(ClientDto clientDto) {
        Client client = ClientMapper.mapToClient(clientDto);
        Client savedClient = clientRepository.save(client);
        return ClientMapper.mapToClientDto(savedClient);
    }

    @Override
    public ClientDto updateClient(Long clientId, ClientDto clientDto) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        client.setCompany(clientDto.getCompany());
        client.setEmail(clientDto.getEmail());
        client.setMetaKey(clientDto.getMetaKey());
        client.setG4Key(clientDto.getG4Key());
        Client updatedClient = clientRepository.save(client);
        return ClientMapper.mapToClientDto(updatedClient);
    }

    @Override
    public void deleteClient(Long clientId) {

        userRepository.deleteById(clientId);
        clientRepository.deleteById(clientId);
    }

    @Override
    public List<ClientDto> getAllClients() {
        return clientRepository.findAll().stream()
                .map(ClientMapper::mapToClientDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDto getClientById(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        return ClientMapper.mapToClientDto(client);
    }
}

