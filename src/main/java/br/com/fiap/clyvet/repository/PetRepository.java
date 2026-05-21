package br.com.fiap.clyvet.repository;

import br.com.fiap.clyvet.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    // Busca todos os pets de um determinado tutor
    List<Pet> findByTutorId(Long tutorId);

    // Filtrar pets pela espécie (ex: "Cachorro")
    List<Pet> findByEspecieIgnoreCase(String especie);
}