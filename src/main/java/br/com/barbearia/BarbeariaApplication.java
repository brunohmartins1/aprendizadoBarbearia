package br.com.barbearia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BarbeariaApplication {
    public static void main(String[] args) {
        // Isso inicia o servidor web na porta 8080
        SpringApplication.run(BarbeariaApplication.class, args);
        System.out.println("\n🚀 Servidor Online em http://localhost:8080");
    }
}