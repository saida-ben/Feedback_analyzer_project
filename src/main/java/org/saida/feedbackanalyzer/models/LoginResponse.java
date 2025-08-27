package org.saida.feedbackanalyzer.models;


import java.util.Set;

public class LoginResponse {
    private int userId;
    private String firstName;
    private String lastName;
    private String role;
    private Set<String> permissions;

    public LoginResponse() {}

    public LoginResponse(int userId, String firstName, String lastName,
                         String role, Set<String> permissions) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.permissions = permissions;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Set<String> getPermissions() { return permissions; }
    public void setPermissions(Set<String> permissions) { this.permissions = permissions; }
}

