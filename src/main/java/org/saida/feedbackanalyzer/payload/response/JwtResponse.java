package org.saida.feedbackanalyzer.payload.response;

public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private int id;
    private String email;  // au lieu de username
    private String role;   // un seul rôle

    public JwtResponse(String accessToken, int id, String email, String role) {
        this.token = accessToken;
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public String getAccessToken() { return token; }
    public void setAccessToken(String accessToken) { this.token = accessToken; }

    public String getTokenType() { return type; }
    public void setTokenType(String tokenType) { this.type = tokenType; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
