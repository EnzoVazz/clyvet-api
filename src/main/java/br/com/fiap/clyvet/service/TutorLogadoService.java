package br.com.fiap.clyvet.service;

import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.repository.TutorRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class TutorLogadoService {

    private final TutorRepository tutorRepository;

    public TutorLogadoService(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    public Tutor obterOuCriar() {
        String username = usernameAtual();
        String chave = chaveDoLogin(username);
        return tutorRepository.findByCpf(chave).orElseGet(() -> {
            Tutor tutor = new Tutor();
            tutor.setNome(nomeAmigavel(username));
            tutor.setCpf(chave);
            tutor.setTelefone("(11) 98800-2152");
            return tutorRepository.save(tutor);
        });
    }

    private String usernameAtual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || auth.getName().isBlank()) {
            return "tutor.lucas";
        }
        return auth.getName().trim();
    }

    private String chaveDoLogin(String username) {
        return username.length() <= 14 ? username : username.substring(0, 14);
    }

    private String nomeAmigavel(String username) {
        int ponto = username.indexOf('.');
        String base = ponto >= 0 && ponto < username.length() - 1
                ? username.substring(ponto + 1)
                : username;
        if (base.isBlank()) {
            return "Tutor";
        }
        return base.substring(0, 1).toUpperCase() + base.substring(1);
    }
}
