package net.groupymes.gpy.dto;
import net.groupymes.gpy.security.jwt.AuthResponse;

public class CustomAuthResponse {

    private AuthResponse.Status status;
    private String message;
    private String accessToken;
    private String refreshToken;

    public CustomAuthResponse(AuthResponse.Status status, String message, String accessToken, String refreshToken) {
        this.status = status;
        this.message = message;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    // Getters y setters
    public AuthResponse.Status getStatus() {
        return status;
    }

    public void setStatus(AuthResponse.Status status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
