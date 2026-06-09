
package com.CounterX.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class LoginDTO {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email Format")
    @Pattern(
            regexp = "^[A-Za-z][A-Za-z0-9]*@gmail\\.com$",
            message = "Email must start with a letter and end with @gmail.com"
    )
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d).{6,}$",
            message = "Password must contain letters, numbers and be at least 6 characters"
    )
    private String password;

    public LoginDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
