package net.groupymes.gpy.controller;

import net.groupymes.gpy.dto.ClientDto;
import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.model.User;
import net.groupymes.gpy.repository.ClientRepository;
import net.groupymes.gpy.repository.UserRepository;
import net.groupymes.gpy.service.ClientService;
import okhttp3.*;
import okhttp3.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/analytics")
public class GoogleAnalyticsController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private ClientRepository clientRepository;

    // URL del endpoint de la API de Google Analytics
    private static final String GA_API_URL = "https://analyticsdata.googleapis.com/v1beta/properties/";

    // Aquí va el token de acceso a Google OAuth 2.0 del usuario
    private static final String ACCESS_TOKEN = "OAUTH_ACCESS_TOKEN";

    @GetMapping("/{clientId}")
    public ResponseEntity<?> getGoogleAnalyticsMetrics(@PathVariable Long clientId) {
        ClientDto clientOptional = clientService.getClientById(clientId);

        if (clientOptional == null) {
            return ResponseEntity.badRequest().body("Cliente no encontrado");
        }

        Client client = clientRepository.findClientByEmail(clientOptional.getEmail());
        String g4Key = client.getG4Key();

        if (g4Key == null || g4Key.isEmpty()) {
            return ResponseEntity.badRequest().body("El cliente no tiene una clave de Google Analytics configurada");
        }

        // Construir la URL de la API de Google Analytics con la clave g4Key
        String analyticsEndpoint = GA_API_URL + g4Key + ":runReport";

        // Construir el cuerpo de la solicitud de métrica(PRUEBA)
        String requestBody = "{ \"metrics\": [ { \"name\": \"activeUsers\" } ], \"dateRanges\": [ { \"startDate\": \"2023-01-01\", \"endDate\": \"2023-12-31\" } ] }";

        // Realizar la solicitud a la API de Google Analytics
        try {
            OkHttpClient clientHttp = new OkHttpClient();
            RequestBody body = RequestBody.create(requestBody, MediaType.parse("application/json"));

            Request request = new Request.Builder()
                    .url(analyticsEndpoint)
                    .addHeader("Authorization", "Bearer " + ACCESS_TOKEN)
                    .post(body)
                    .build();

            Response response = clientHttp.newCall(request).execute();
            if (!response.isSuccessful()) {
                return ResponseEntity.status(response.code()).body("Error al obtener métricas de Google Analytics");
            }

            return ResponseEntity.ok(response.body().string());

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error interno del servidor al conectar con Google Analytics");
        }
    }
}

