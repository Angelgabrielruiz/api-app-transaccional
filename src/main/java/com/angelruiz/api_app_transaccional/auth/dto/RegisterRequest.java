// RegisterRequest.java
package com.angelruiz.api_app_transaccional.auth.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Nombre requerido")
    private String name;

    @NotBlank(message = "Email requerido")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Password requerido")
    @Size(min = 6, message = "Mínimo 6 caracteres")
    private String password;
}