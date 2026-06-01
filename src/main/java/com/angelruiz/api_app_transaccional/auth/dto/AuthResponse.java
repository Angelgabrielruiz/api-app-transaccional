// AuthResponse.java — espeja exactamente lo que Flutter espera
package com.angelruiz.api_app_transaccional.auth.dto;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private UserData user;         // objeto anidado = { id, name, email }

    @Getter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserData {
        private Long id;
        private String name;
        private String email;
    }
}