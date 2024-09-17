package net.groupymes.gpy.controller;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.model.User;
import net.groupymes.gpy.repository.ClientRepository;
import net.groupymes.gpy.repository.UserDetailsRepositoryService;
import net.groupymes.gpy.repository.UserRepository;
import net.groupymes.gpy.security.jwt.*;
import net.groupymes.gpy.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authentication")
public class UserController {

    @Autowired
    private UserDetailsRepositoryService userDetailsService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private Token accessToken;

    /*@PostConstruct
    public void init() {
        User admin = userRepository.findByUsername("joselu");
        User pringao = userRepository.findByUsername("perro");

        Client joselu = new Client("joselu", "joselu@gmail.com", admin);
        Client perro = new Client("perro", "perrete@perrete.com", pringao);

        // Asociar el User al Client
        joselu.setUser(admin);
        perro.setUser(pringao);

        // Guardar los clientes con la asociación a User
        clientRepository.save(joselu);
        clientRepository.save(perro);
    }*/



    //login notCookie
    @PostMapping("/login")
    public ResponseEntity<?> createAuthToken(@RequestBody LoginRequest loginRequest) throws Exception {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            accessToken = jwtTokenProvider.generateToken(userDetails);
            Token refreshToken = jwtTokenProvider.generateRefreshToken(userDetails);

            User user = userRepository.findByUsername(loginRequest.getUsername());
            user.setUserToken(accessToken.getTokenValue());

            userRepository.save(user);

            // Retornar los tokens en el cuerpo de la respuesta utilizando la clase CustomAuthResponse
            return ResponseEntity.ok(new CustomAuthResponse(AuthResponse.Status.SUCCESS, "Authentication Successful", accessToken.getTokenValue(), refreshToken.getTokenValue()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(new CustomAuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed", null, null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new CustomAuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed", null, null));
        }
    }


//POST PARA REGISTRAR UN USUARIO

//REVISAR
@GetMapping("/validate")
public ResponseEntity<?> validateToken(HttpServletRequest request) {
    // Extraer el token del encabezado Authorization
    String token = jwtTokenProvider.resolveToken(request);

    if (token == null || token.isEmpty()) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new AuthResponse(AuthResponse.Status.FAILURE, "No JWT token provided", null));
    }

    try {
        // Validar el token
        boolean valid = jwtTokenProvider.validateToken(token);

        return ResponseEntity.ok(new AuthResponse(valid ? AuthResponse.Status.SUCCESS : AuthResponse.Status.FAILURE,
                valid ? "Authentication Successful" : "Authentication Failed",
                token));
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new AuthResponse(AuthResponse.Status.FAILURE, "Authentication Failed: " + e.getMessage(), null));
    }
}

}
