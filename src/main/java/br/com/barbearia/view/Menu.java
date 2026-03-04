package br.com.barbearia.view;

import br.com.barbearia.model.Agendamento;
import br.com.barbearia.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.util.Scanner;

@Component
public class Menu {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    private Scanner scanner = new Scanner(System.in);

    @PostConstruct
    public void exibirMenu() {
        // Seu código de menu aqui.
        // Use agendamentoRepository.save(objeto) em vez de .salvar()
    }
}