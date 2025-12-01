package com.sarf.ms_usuario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

// ja que estamos implementando o nosso proprio Controller de Auth.
@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class MsUsuarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsUsuarioApplication.class, args);
        System.out.println("MS-USUARIO: Serviço de Autenticação inicializado na porta 3004.");
    }
}