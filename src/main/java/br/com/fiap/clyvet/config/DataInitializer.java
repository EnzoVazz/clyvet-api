package br.com.fiap.clyvet.config;

import br.com.fiap.clyvet.model.Usuario;
import br.com.fiap.clyvet.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {
            
            Usuario vet = new Usuario();
            // Nome alterado para fugir do bloqueio do Oracle!
            vet.setUsername("vet.enzo"); 
            vet.setPassword(passwordEncoder.encode("123456"));
            vet.setRole("ROLE_VETERINARIO");

            Usuario tutor = new Usuario();
            // Nome alterado para fugir do bloqueio do Oracle!
            tutor.setUsername("tutor.lucas"); 
            tutor.setPassword(passwordEncoder.encode("123456"));
            tutor.setRole("ROLE_TUTOR");

            usuarioRepository.save(vet);
            usuarioRepository.save(tutor);

            System.out.println("✅ Usuários de teste criados com sucesso no Oracle!");
        }
    }
}