package br.com.barbearia.controller;

import br.com.barbearia.model.Cliente;
import br.com.barbearia.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller; // Mudança importante aqui
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/")
    public String login(@AuthenticationPrincipal OAuth2User principal) {
        if (principal != null) {
            String email = principal.getAttribute("email");
            String nome = principal.getAttribute("name");

            // Verifica se o cliente já existe, senão salva
            if (!clienteRepository.existsByEmail(email)) {
                Cliente novo = new Cliente();
                novo.setNome(nome);
                novo.setEmail(email);
                clienteRepository.save(novo);
                System.out.println("✅ Novo cliente cadastrado: " + nome);
            }

            // AGORA EM VEZ DE TEXTO, ELE VAI PARA A SUA PÁGINA
            return "redirect:/index.html";
        }

        return "redirect:/login";
    }
}