package net.groupymes.gpy.controller;

import lombok.AllArgsConstructor;
import net.groupymes.gpy.dto.ClientDto;
import net.groupymes.gpy.exception.CustomException;
import net.groupymes.gpy.exception.ResourceNotFoundException;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private ClientService clientService;


    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto) {
        ClientDto newClient = clientService.createClient(clientDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newClient);
    }

    @PutMapping("/update/{clientId}")
    @PreAuthorize("hasRole('ADMIN') or #clientDto.username == authentication.name")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long clientId, @RequestBody ClientDto clientDto) {
        ClientDto updatedClient = clientService.updateClient(clientId, clientDto);
        return ResponseEntity.ok(updatedClient);
    }


    @DeleteMapping("/delete/{clientId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteClient(@PathVariable Long clientId) {
        clientService.deleteClient(clientId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/{clientId}")
    @PreAuthorize("hasRole('ADMIN') or #clientDto.username == authentication.name")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long clientId) {
        ClientDto client = clientService.getClientById(clientId);
        return ResponseEntity.ok(client);
    }


    //CRUD
    //Build Add Employee REST API

    //POST -> Create client
    /*@PostMapping
    public ResponseEntity<Object> createClient(@RequestBody ClientDto clientDto){
        try {
            ClientDto createdClient = clientService.createClient(clientDto);
            return ResponseEntity.ok(createdClient);
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //GET by ID
    @GetMapping("{id}")
    public ResponseEntity<Object> getClientById(@PathVariable Long id){
        ClientDto clientDto = clientService.getClientById(id);
        return ResponseEntity.ok(clientDto);
    }

    //GET all
    @GetMapping
    public ResponseEntity<List<ClientDto>> getAllClients() {
        List<ClientDto> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }

    //PUT => Update client info
    @PutMapping("/{clientId}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long clientId, @RequestBody ClientDto clientDto) {
        try {
            ClientDto updatedClient =  clientService.updateClient(clientId, clientDto);
            return ResponseEntity.ok(updatedClient);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    //DELETE
    @DeleteMapping("/{clientId}")
    public ResponseEntity<String> deleteClient(@PathVariable Long clientId) {
        try {
            clientService.deleteClient(clientId);
            return ResponseEntity.ok("Client with id " + clientId + " deleted succesfully!"); //200 para indicar que la operación fue exitosa
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); //404 Not Found si no existe
        }
    }
*/
}
