package com.login.api_login.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.api_login.DTOs.EmailDTO;
import com.login.api_login.DTOs.LoginDTO;
import com.login.api_login.DTOs.RegistroDTO;

import com.login.api_login.DTOs.ResponseLoginDTO;
import com.login.api_login.Domain.UserRole;
import com.login.api_login.Models.Users;
import com.login.api_login.Repository.UsuariosRepository;
import com.login.api_login.Services.EmailProducer;
import com.login.api_login.Services.TokenService;


@RestController
@RequestMapping("/home")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuariosRepository usuariosRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private EmailProducer emailProducer;


    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody LoginDTO data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.senha());

        var auth = this.authenticationManager.authenticate(usernamePassword);

        var token = tokenService.gerarToken((Users) auth.getPrincipal());

        return ResponseEntity.ok(new ResponseLoginDTO(token));
    }


    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody RegistroDTO data){
        if(this.usuariosRepository.findByEmail(data.email()).isPresent()){
             return ResponseEntity.badRequest().build();
            }

        String senhaCriptografada = new BCryptPasswordEncoder().encode(data.senha());
        Users novoUsuario = new Users(data.email(), senhaCriptografada, UserRole.USER);
        this.usuariosRepository.save(novoUsuario);

        emailProducer.enviarEmail(
            new EmailDTO(
                data.email(),
                "Cadastro realizado",
                "Sua conta foi criada com sucesso!"
            )
        );

        return ResponseEntity.ok().build();
    }

}
