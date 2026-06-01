// LoginRequest.java
package com.angelruiz.api_app_transaccional.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Email requerido")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Password requerido")
    private String password;
}