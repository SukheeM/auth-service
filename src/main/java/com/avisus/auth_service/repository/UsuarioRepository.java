package com.avisus.auth_service.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.avisus.auth_service.model.Usuario;
import java.util.Optional;


//interfaz  para busqueda por email
public interface UsuarioRepository extends  JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);



    
}
