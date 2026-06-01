package com.angelruiz.api_app_transaccional.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Spring genera: SELECT * FROM users WHERE email = ?
    // Optional porque el usuario puede no existir — evita NullPointerException
    Optional<User> findByEmail(String email);
}