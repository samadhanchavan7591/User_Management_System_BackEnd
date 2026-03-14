package UserManagements;


import java.util.List;

public class JwtResponse {
    private String token;
    private List<String> roles;

    // The constructor MUST match the call: (String, List<String>)
    public JwtResponse(String token, List<String> roles) {
        this.token = token;
        this.roles = roles;
    }

    // Getters are REQUIRED for Spring to convert this object to JSON for React
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
