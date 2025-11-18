package com.aviamentosprimavera.repository;

import com.aviamentosprimavera.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends {
    JpaRepository<Usuario, Long> {
        Optional<Usuario> finByEmail(String email);
        boolean existsByEmail(String email);
    }
    
}
