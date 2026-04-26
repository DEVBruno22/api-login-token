package com.login.api_login.Services;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.login.api_login.Models.Users;

@Service
public class TokenService {
    
    public String gerarToken(Users user){

        
        try{
            Algorithm algorithm = Algorithm.HMAC256("secret");

            return JWT.create()
                .withIssuer("Login-api")
                .withSubject(user.getEmail())
                .withExpiresAt(this.gerarExpiracao())
                .sign(algorithm);
        }catch(JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token", exception);
        }


        

    }

        public String validarToken(String token){
            try{
                Algorithm algorithm = Algorithm.HMAC256("secret");

                return JWT.require(algorithm)
                .withIssuer("Login-api")
                .build()
                .verify(token)
                .getSubject();

            }catch(JWTVerificationException exception){
                return  null;
            }
        }


    private Instant gerarExpiracao(){
        return LocalDateTime.now()
        .plusHours(2)
        .toInstant(ZoneOffset.of("-03:00"));
    }

}
