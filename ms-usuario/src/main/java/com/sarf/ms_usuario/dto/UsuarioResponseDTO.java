package com.sarf.ms_usuario.dto;

// DTO para enviar o Token JWT apos o login bem-sucedido
public class UsuarioResponseDTO {
    private String token;
    private String username;
    private String message;
    private String role;
    private String cpf;


    // Construtores
    public UsuarioResponseDTO(String token, String username, String role, String cpf, String message) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.cpf = cpf;
        this.message=message;
    }

    public UsuarioResponseDTO(String message) {
        this.token = null;
        this.username = null;
        this.role = null;
        this.cpf = null;
        this.message = message;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }
    
    public String getRole() {
        return role;
    }

    public String getCpf() {
        return cpf;
    }

    public String getMessage() {
        return message;
    }
}