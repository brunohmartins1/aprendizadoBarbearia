package br.com.barbearia.controller;

import br.com.barbearia.model.Cliente;
import br.com.barbearia.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // Lista todos os clientes cadastrados no banco
    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    // Endpoint de cadastro que valida o e-mail real
    @PostMapping("/cadastrar")
    public ResponseEntity<String> cadastrar(@Valid @RequestBody Cliente cliente) {
        if (repository.existsByEmail(cliente.getEmail())) {
            return ResponseEntity.badRequest().body("Erro: Este e-mail já está em uso!");
        }
        repository.save(cliente);
        return ResponseEntity.ok("Cliente " + cliente.getNome() + " cadastrado com sucesso!");
    }
}