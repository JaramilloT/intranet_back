package com.intranet.demo.entity.dto;

import javax.management.relation.Role;
import java.util.Set;

public class LoginResponse {
    private String token;
    private String type = "Bearer";
    private String email;
    private Long id;
    private Set<Role> roles;

    public LoginResponse(String token, String username, Long id, Set<com.intranet.demo.entity.Role> roles) {
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}