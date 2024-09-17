package net.groupymes.gpy.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import net.groupymes.gpy.dto.ClientDto;
import net.groupymes.gpy.exception.CustomException;
import net.groupymes.gpy.exception.ResourceNotFoundException;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.model.User;
import net.groupymes.gpy.security.jwt.AuthResponse;
import net.groupymes.gpy.security.jwt.JwtTokenProvider;
import net.groupymes.gpy.service.ClientService;
import net.groupymes.gpy.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@AllArgsConstructor
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserService userService;


    @PostMapping("/create")
    public ResponseEntity<?> createClient(@RequestBody ClientDto clientDto, HttpServletRequest request) {

        // Extraer el token del encabezado Authorization
        String token = jwtTokenProvider.resolveToken(request);

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "No JWT token provided", null));
        }

        try {
            // Validar el token
            boolean valid = jwtTokenProvider.validateToken(token);

            Authentication a = jwtTokenProvider.getAuthentication(token);

            if(a.getAuthorities().toString().equals("[ROLE_ADMIN]")){
                ClientDto newClient = clientService.createClient(clientDto);
                return ResponseEntity.status(HttpStatus.CREATED).body(newClient);
            }else{
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Operación solo permitida al administrador");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed: " + e.getMessage(), null));
        }

    }

    @PutMapping("/update/{clientId}")
    public ResponseEntity<?> updateClient(@PathVariable Long clientId, @RequestBody ClientDto clientDto, HttpServletRequest request) {

        // Extraer el token del encabezado Authorization
        String token = jwtTokenProvider.resolveToken(request);

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "No JWT token provided", null));
        }

        try {
            // Validar el token
            boolean valid = jwtTokenProvider.validateToken(token);

            Authentication a = jwtTokenProvider.getAuthentication(token);

            if(a.getAuthorities().toString().equals("[ROLE_ADMIN]")){
                ClientDto updatedClient = clientService.updateClient(clientId, clientDto);
                return ResponseEntity.ok(updatedClient);
            }else{
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Operación solo permitida al administrador");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed: " + e.getMessage(), null));
        }



    }


    @DeleteMapping("/delete/{clientId}")
    public ResponseEntity<?> deleteClient(@PathVariable Long clientId,HttpServletRequest request) {

        // Extraer el token del encabezado Authorization
        String token = jwtTokenProvider.resolveToken(request);

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "No JWT token provided", null));
        }

        try {
            // Validar el token
            boolean valid = jwtTokenProvider.validateToken(token);

            Authentication a = jwtTokenProvider.getAuthentication(token);

            if(a.getAuthorities().toString().equals("[ROLE_ADMIN]")){
                clientService.deleteClient(clientId);
                return ResponseEntity.status(HttpStatus.OK).body("Usuario con Id "+clientId+" eliminado.");
            }else{
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Operación solo permitida al administrador");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed: " + e.getMessage(), null));
        }



    }

    @GetMapping("/{clientId}")
    public ResponseEntity<?> getClientById(@PathVariable Long clientId, HttpServletRequest request) {
        // Extraer el token del encabezado Authorization
        String token = jwtTokenProvider.resolveToken(request);

        if (token == null || token.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "No JWT token provided", null));
        }

        try {
            // Validar el token
            boolean valid = jwtTokenProvider.validateToken(token);

            Authentication a = jwtTokenProvider.getAuthentication(token);

            if(a.getAuthorities().toString().equals("[ROLE_ADMIN]")) return ResponseEntity.ok(clientService.getClientById(clientId));

            User u = userService.findByUsername(a.getName());

            if(Objects.equals(u.getClient().getId(), clientId)) return ResponseEntity.ok(clientService.getClientById(clientId));
            return ResponseEntity.status(403).body("Este cliente no es tuyo, pillín");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed: " + e.getMessage(), null));
        }
        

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
