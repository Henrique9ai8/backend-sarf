package com.sarf.ms_usuario.controller;

import com.sarf.ms_usuario.dto.LoginRequestDTO;
import com.sarf.ms_usuario.dto.RegistrarRequestDTO;
import com.sarf.ms_usuario.dto.UsuarioResponseDTO;
import com.sarf.ms_usuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/auth") 
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Construtor para injeção de dependência
    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registrar")

    public ResponseEntity<String> registerUser(@RequestBody RegistrarRequestDTO signUpRequest) {

        if (usuarioService.existsByUsername(signUpRequest.getUsername())) { 
            return new ResponseEntity<>("Username já em uso!", HttpStatus.BAD_REQUEST);
        }

        if (usuarioService.existsByEmail(signUpRequest.getEmail())) {
            return new ResponseEntity<>("Email já em uso!", HttpStatus.BAD_REQUEST);
        }

        usuarioService.registerNewUser(signUpRequest);

        return new ResponseEntity<>("Usuário registrado com sucesso!", HttpStatus.CREATED);
    }

    // Endpoint de login (Autenticacao)
    @PostMapping("/login")
    public ResponseEntity<UsuarioResponseDTO> authenticateUser(@RequestBody LoginRequestDTO loginRequest) {
        
        UsuarioResponseDTO response = usuarioService.authenticate(loginRequest);
        
        if (response.getToken() != null) {
            return ResponseEntity.ok(response);
        } else {
            return new ResponseEntity<>(new UsuarioResponseDTO(null, "Credenciais inválidas"), HttpStatus.UNAUTHORIZED);
        }
    }
}