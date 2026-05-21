package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {
    
	// Busca um tutor no banco de dados usando o CPF exato
    Optional<Tutor> findByCpf(String cpf);
    
    boolean existsByCpf(String cpf);
}