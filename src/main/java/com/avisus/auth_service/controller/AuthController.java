package com.avisus.auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.avisus.auth_service.dto.LoginRequest;
import com.avisus.auth_service.dto.RegistroRequest;
import com.avisus.auth_service.model.Usuario;
import com.avisus.auth_service.service.UsuarioService;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registrar(@Valid @RequestBody RegistroRequest request){
        Usuario user = new Usuario();
        user.setNombre(request.getName());
        user.setCorreo(request.getEmail());
        user.setContrasena(request.getPassword());
        user.setRol(Usuario.Rol.USUARIO);
        //resultado
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.registrar(user));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request){
        return ResponseEntity.ok(usuarioService.login(request));
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hola(){
        return ResponseEntity.ok("Hello word!");
    }
}