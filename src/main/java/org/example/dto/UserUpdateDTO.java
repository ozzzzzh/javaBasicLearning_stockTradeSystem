package org.example.dto;
import java.math.BigDecimal;

public class UserUpdateDTO {
    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    private String email;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private String username;
}
