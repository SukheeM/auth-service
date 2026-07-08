package com.avisus.auth_service.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.avisus.auth_service.dto.LoginRequest;
import com.avisus.auth_service.model.Usuario;
import com.avisus.auth_service.repository.UsuarioRepository;
import com.avisus.auth_service.security.JwtService;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository usuarioRepository, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
    }

    public Usuario registrar(Usuario usuario) {
        // Se crea un nuevo string de hash que toma el get de la contraseña y lo pasa por
        // el encoder para obtener un hash y despues settear este hash como la contraseña
        // del usuario
        String hash = passwordEncoder.encode(usuario.getContrasena());
        usuario.setContrasena(hash);

        // uso el metodo save() de jpaRepository para poder guardarlo en la interfaz de
        // UsuarioRepository.
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return usuarioGuardado; // retornamos el usuario guardado despues de los 2 pasos de hasheo y guardado en
                                // repository
    }

    public String login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        if (!passwordEncoder.matches(request.getPassword(), usuario.getContrasena())) {
            throw new RuntimeException("credenciales incorrectas");
        }
        return jwtService.generarToken(usuario.getCorreo());
    }
}