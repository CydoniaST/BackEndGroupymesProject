package net.groupymes.gpy.service;

import net.groupymes.gpy.dto.ClientDto;
import net.groupymes.gpy.exception.CustomException;
import net.groupymes.gpy.exception.ResourceNotFoundException;
import net.groupymes.gpy.mapper.ClientMapper;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService{

    private final ClientRepository clientRepository;

    @Autowired
    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public ClientDto createClient(ClientDto clientDto) {
        try {
            Client client = ClientMapper.mapToClient(clientDto);
            Client clientSearch = clientRepository.findClientByEmail(client.getEmail());
            if(clientSearch == null){
                Client savedClient = clientRepository.save(client);
                return ClientMapper.mapToClientDto(savedClient);
            } else throw new CustomException("El correo ya está en uso. Por favor, usa un correo diferente.");

        } catch (DataIntegrityViolationException e) {
            // Lanza una excepción personalizada o devuelve un error con un mensaje claro
            throw new CustomException("El correo ya está en uso. Por favor, usa un correo diferente.");
        }
    }

    @Override
    public ClientDto getClientById(Long clientId) {

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("El cliente con id " + clientId + " no existe."));

        return ClientMapper.mapToClientDto(client);
    }


    @Override
    public List<ClientDto> getAllClients() {
        List<Client> clients = clientRepository.findAll();
        return clients.stream()
                .map(ClientMapper::mapToClientDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new ResourceNotFoundException("El cliente con id " + clientId + " no existe.");
        }
        clientRepository.deleteById(clientId);
    }

    @Override
    public ClientDto updateClient(Long clientId, ClientDto clientDto) {
        Client existingClient = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("El cliente con id " + clientId + " no existe."));

        // Actualizar los detalles del cliente existente con los valores del DTO
        existingClient.setCompany(clientDto.getCompany());
        existingClient.setEmail(clientDto.getEmail());
        // Actualiza otros atributos según sea necesario

        Client updatedClient = clientRepository.save(existingClient);
        return ClientMapper.mapToClientDto(updatedClient);
    }

}
