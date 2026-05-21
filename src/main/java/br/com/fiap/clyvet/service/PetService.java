package br.com.fiap.clyvet.service;

import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PetService {

    private final PetRepository petRepository;

    
    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public String gerarAlertaClinico(Long petId) {
        Optional<Pet> petOpt = petRepository.findById(petId);

        if (petOpt.isEmpty()) {
            throw new RuntimeException("Pet não encontrado no sistema.");
        }

        Pet pet = petOpt.get();
        Integer idade = pet.getIdade();

        
        if (idade == null) {
            return "Alerta Pendente: A idade do Pet não foi informada no cadastro.";
        }

        
        if (idade <= 1) {
            return "Fase: Filhote - Ação Recomendada: Foco em Vacinas Primárias e Vermifugação.";
        } else if (idade <= 7) {
            return "Fase: Adulto - Ação Recomendada: Prevenção Padrão e Controle Nutricional.";
        } else {
            return "Fase: Sênior - Ação Recomendada: Check-up Geriátrico e Score de Risco Requerido.";
        }
    }
}