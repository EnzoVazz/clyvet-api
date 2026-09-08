package br.com.fiap.clyvet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) 
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .requestMatchers("/login", "/logout").permitAll()
                .requestMatchers("/api/prontuarios/**", "/api/clinicas/**").hasRole("VETERINARIO")
                .requestMatchers("/api/pets/**").hasAnyRole("TUTOR", "VETERINARIO")
                .requestMatchers("/agendamento/**").hasRole("TUTOR")
                .requestMatchers("/prontuario/**").hasRole("VETERINARIO")
                .requestMatchers("/home").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                    .loginPage("/login") 
                    .defaultSuccessUrl("/home", true) 
                    .permitAll()
                )
                .logout(logout -> logout
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/login?logout")
                    .permitAll()
                )
                .exceptionHandling(ex -> ex
                    .accessDeniedPage("/home?acessoNegado")
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}