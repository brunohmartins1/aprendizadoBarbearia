package br.com.barbearia.controller;

import br.com.barbearia.model.Agendamento;
import br.com.barbearia.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Agora retorna dados, não páginas
@RequestMapping("/api/agendamentos") // Rota padrão de API
@CrossOrigin(origins = "http://localhost:3000") // Libera o React para acessar o Java
public class AgendamentoController {

    @Autowired
    private AgendamentoRepository repository;

    // Rota para o React buscar todos os agendamentos
    @GetMapping
    public List<Agendamento> listar() {
        return repository.findAll();
    }

    // Rota para o React salvar um novo agendamento
    @PostMapping
    public Agendamento salvar(@RequestBody Agendamento agendamento) {
        // No React, enviaremos um objeto JSON que o Spring converte automaticamente
        return repository.save(agendamento);
    }
}