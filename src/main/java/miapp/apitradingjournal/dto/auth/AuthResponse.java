package miapp.apitradingjournal.dto.auth;

public class AuthResponse {

    private final String token;
    private final String type = "bearer";

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
    }
}
