package com.sarf.ms_usuario.service;

import com.sarf.ms_usuario.dto.UsuarioResponseDTO;
import com.sarf.ms_usuario.dto.LoginRequestDTO;
import com.sarf.ms_usuario.dto.RegistrarRequestDTO;
import com.sarf.ms_usuario.model.Usuario;
import com.sarf.ms_usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean existsByUsername(String username) {
        // Garantindo que a chamada retorna o primitivo
        return usuarioRepository.existsByUsername(username); 
    }

    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    // Logica para registrar um novo usuario
    public void registerNewUser(RegistrarRequestDTO request) {
        Usuario user = new Usuario();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setCpf(request.getCpf());
        // Criptografa a senha usando o injetado PasswordEncoder
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : "USER");

        usuarioRepository.save(user);
    }

    // Logica para autenticar o usuario e gerar token
    public UsuarioResponseDTO authenticate(LoginRequestDTO request) {
        Optional<Usuario> userOpt = usuarioRepository.findByUsername(request.getUsername());

        if (userOpt.isPresent()) {
            Usuario user = userOpt.get();
            // Verifica se a senha fornecida corresponde a senha criptografada
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {

                // TOKEN MOCK: Geracao de um UUID como token JWT simulado
                String mockToken = UUID.randomUUID().toString();                 
                return new UsuarioResponseDTO(
                    mockToken,
                    user.getUsername(),
                    user.getRole(),
                    user.getCpf(),
                    "Login bem-sucedido.");
            }
        }
        
        // Falha na autenticacao
        return new UsuarioResponseDTO( "Credenciais invalidas.");
    }
}