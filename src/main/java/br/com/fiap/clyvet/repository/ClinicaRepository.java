package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClinicaRepository extends JpaRepository<Clinica, Long> {

    // Busca uma clínica pelo CNPJ 
    Optional<Clinica> findByCnpj(String cnpj);
    
    // Verifica se já existe uma clínica com esse CNPJ 
    boolean existsByCnpj(String cnpj);
}