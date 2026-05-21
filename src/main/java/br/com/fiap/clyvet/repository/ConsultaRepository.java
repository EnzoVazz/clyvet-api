package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    // Busca o histórico de consultas de um pet específico
    List<Consulta> findByPetId(Long petId);

    // Filtra as consultas pelo status (ex: "Agendada", "Realizada")
    List<Consulta> findByStatusIgnoreCase(String status);
}