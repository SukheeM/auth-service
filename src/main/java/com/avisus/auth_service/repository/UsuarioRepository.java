package com.avisus.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.avisus.auth_service.model.Usuario;
import java.util.Optional;


//interfaz  para busqueda por correo
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByCorreo(String correo);
}