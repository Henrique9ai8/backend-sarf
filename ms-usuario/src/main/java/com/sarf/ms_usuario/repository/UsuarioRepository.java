package com.sarf.ms_usuario.repository;

import com.sarf.ms_usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Metodo para buscar um usuario pelo nome de usuario (usado no login)
    Optional<Usuario> findByUsername(String username);

    // Metodo para verificar se um usuario com o email ja existe
    Boolean existsByEmail(String email);
    
    // Metodo para verificar se um usuario com o nome de usuario ja existe
    Boolean existsByUsername(String username);
}

