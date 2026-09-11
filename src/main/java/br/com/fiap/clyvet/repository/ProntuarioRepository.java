package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Prontuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProntuarioRepository extends JpaRepository<Prontuario, Long> {

    @Query("SELECT p FROM Prontuario p LEFT JOIN FETCH p.pet")
    List<Prontuario> findAllWithPet();

    @Query("SELECT p FROM Prontuario p LEFT JOIN FETCH p.pet WHERE p.id = :id")
    Optional<Prontuario> findByIdWithPet(@Param("id") Long id);
}