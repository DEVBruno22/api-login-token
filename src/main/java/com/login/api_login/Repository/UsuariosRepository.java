package com.login.api_login.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.login.api_login.Models.Users;

@Repository
public interface UsuariosRepository extends JpaRepository<Users, Long> {

    Optional<UserDetails> findByEmail(String email);
    
}
