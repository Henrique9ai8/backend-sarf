package com.sarf.ms_usuario.dto;

// DTO para receber os dados do formulario de registro
public class RegistrarRequestDTO {
    private String username;
    private String email;
    private String password;
    private String role;
    private String cpf;
    private String telefone;

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCpf(){
        return cpf;
    }

    public void setCpf(String cpf){
        this.cpf=cpf;
    }

    public String getTelefone(){
        return telefone;
    }

    public void setTelefone(String cpf){
        this.telefone=telefone;
    }
}

