package br.com.fiap.clyvet.config;

import br.com.fiap.clyvet.model.Clinica;
import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.model.Usuario;
import br.com.fiap.clyvet.model.Veterinario;
import br.com.fiap.clyvet.repository.ClinicaRepository;
import br.com.fiap.clyvet.repository.TutorRepository;
import br.com.fiap.clyvet.repository.UsuarioRepository;
import br.com.fiap.clyvet.repository.VeterinarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TutorRepository tutorRepository;
    private final VeterinarioRepository veterinarioRepository;
    private final ClinicaRepository clinicaRepository;

    public DataInitializer(UsuarioRepository usuarioRepository,
                           PasswordEncoder passwordEncoder,
                           TutorRepository tutorRepository,
                           VeterinarioRepository veterinarioRepository,
                           ClinicaRepository clinicaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.tutorRepository = tutorRepository;
        this.veterinarioRepository = veterinarioRepository;
        this.clinicaRepository = clinicaRepository;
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

        if (tutorRepository.count() == 0) {
            Tutor lucas = new Tutor();
            lucas.setNome("Lucas");
            lucas.setCpf("tutor.lucas");
            lucas.setTelefone("(11) 98800-2152");
            tutorRepository.save(lucas);
        }

        if (veterinarioRepository.count() == 0) {
            Veterinario enzo = new Veterinario();
            enzo.setNome("Enzo");
            enzo.setCrmv("SP-561702");
            enzo.setTelefone("(11) 98800-1702");
            veterinarioRepository.save(enzo);
        }

        if (clinicaRepository.count() == 0) {
            Clinica clinica = new Clinica();
            clinica.setNome("ClyVet");
            clinica.setCnpj("12.345.678/0001-90");
            clinica.setLogradouro("Av. Paulista, 1000");
            clinicaRepository.save(clinica);
        }
    }
}