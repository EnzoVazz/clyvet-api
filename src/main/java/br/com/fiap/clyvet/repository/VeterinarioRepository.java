package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {

    // Busca um veterinário pelo CRMV
    Optional<Veterinario> findByCrmv(String crmv);
    
    // Verifica se já existe um veterinário com esse CRMV
    boolean existsByCrmv(String crmv);
}