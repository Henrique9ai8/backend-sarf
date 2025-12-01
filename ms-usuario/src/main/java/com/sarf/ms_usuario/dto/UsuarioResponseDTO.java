package com.sarf.ms_usuario.dto;

// DTO para enviar o Token JWT apos o login bem-sucedido
public class UsuarioResponseDTO {
    private String token;
    private String message;

    // Construtores
    public UsuarioResponseDTO(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
