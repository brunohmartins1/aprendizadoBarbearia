package br.com.barbearia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll() // Libera o banco
                        .anyRequest().authenticated() // EXIGE login para tudo, inclusive a home!
                )
                .oauth2Login(withDefaults()) // Ativa o botão do Google
                .csrf(csrf -> csrf.disable()) // Desabilita para não dar erro no banco
                .headers(headers -> headers.frameOptions(frame -> frame.disable())); // Necessário para o H2

        return http.build();
    }
}