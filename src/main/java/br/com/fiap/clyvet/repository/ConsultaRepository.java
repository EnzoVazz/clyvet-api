package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    // Busca o histórico de consultas de um pet específico
    List<Consulta> findByPetId(Long petId);

    @Query("SELECT c FROM Consulta c JOIN FETCH c.pet WHERE c.prontuario IS NULL AND (c.status IS NULL OR UPPER(c.status) <> 'CANCELADA') ORDER BY c.dataConsulta")
    List<Consulta> findSemProntuario();

    @Query("SELECT c FROM Consulta c JOIN FETCH c.pet p JOIN FETCH c.veterinario WHERE p.tutor.id = :tutorId AND UPPER(c.status) = 'AGENDADA' ORDER BY c.dataConsulta")
    List<Consulta> findAgendadasDoTutor(@Param("tutorId") Long tutorId);

    // Filtra as consultas pelo status (ex: "Agendada", "Realizada")
    List<Consulta> findByStatusIgnoreCase(String status);
}