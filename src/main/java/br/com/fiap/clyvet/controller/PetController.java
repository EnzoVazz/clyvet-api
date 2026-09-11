package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.PetDTO;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.repository.PetRepository;
import br.com.fiap.clyvet.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pets")
@Tag(name = "1. Pets", description = "Endpoints para gestão de animais e geração de alertas preventivos")
public class PetController {

    private final PetRepository petRepository;
    private final PetService petService;

    public PetController(PetRepository petRepository, PetService petService) {
        this.petRepository = petRepository;
        this.petService = petService;
    }

    @GetMapping
    @Transactional(readOnly = true)
    @Operation(summary = "Lista todos os Pets", description = "Retorna o cadastro completo de animais. Usado pelo aplicativo mobile na área do veterinário.")
    public List<PetDTO> listarPets() {
        return petRepository.findAll().stream()
                .map(pet -> converterParaDTO(pet, petService.gerarAlertaClinico(pet.getId())))
                .toList();
    }

    @GetMapping("/tutor/{tutorId}")
    @Transactional(readOnly = true)
    @Operation(summary = "Lista os Pets de um Tutor", description = "Retorna apenas os animais vinculados ao identificador do tutor. Usado pelo aplicativo mobile na área do tutor.")
    public List<PetDTO> listarPetsDoTutor(@PathVariable Long tutorId) {
        return petRepository.findByTutorId(tutorId).stream()
                .map(pet -> converterParaDTO(pet, petService.gerarAlertaClinico(pet.getId())))
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um Pet por ID", description = "Retorna os detalhes completos do animal, incluindo os dados de transporte do DTO e a análise preventiva de saúde.")
    public ResponseEntity<PetDTO> buscarPetComAlerta(@PathVariable Long id) {
        Optional<Pet> petOpt = petRepository.findById(id);
        if (petOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pet pet = petOpt.get();
        String alerta = petService.gerarAlertaClinico(id);
        
        return ResponseEntity.ok(converterParaDTO(pet, alerta));
    }

    @PostMapping
    @Operation(summary = "Cadastra um novo Pet", description = "Recebe os dados do animal, vincula ao ID de um Tutor existente e gera automaticamente o Alerta Clínico de acordo com a faixa etária.")
    public ResponseEntity<PetDTO> cadastrarPet(@RequestBody PetDTO petDTO) {
        Pet novoPet = new Pet();
        novoPet.setNome(petDTO.getNome());
        novoPet.setEspecie(petDTO.getEspecie());
        novoPet.setCor(petDTO.getCor());
        novoPet.setIdade(petDTO.getIdade());
        novoPet.setPeso(petDTO.getPeso());

        if (petDTO.getIdTutor() != null) {
            Tutor tutor = new Tutor();
            tutor.setId(petDTO.getIdTutor());
            novoPet.setTutor(tutor);
        }

        Pet petSalvo = petRepository.save(novoPet);
        String alerta = petService.gerarAlertaClinico(petSalvo.getId());
        
        return ResponseEntity.status(201).body(converterParaDTO(petSalvo, alerta));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um Pet", description = "Permite editar informações como peso, idade ou cor do animal, mantendo a consistência do relacionamento com o Tutor.")
    public ResponseEntity<PetDTO> atualizarPet(@PathVariable Long id, @RequestBody PetDTO petDTO) {
        Optional<Pet> petOpt = petRepository.findById(id);
        if (petOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Pet petExistente = petOpt.get();
        petExistente.setNome(petDTO.getNome());
        petExistente.setEspecie(petDTO.getEspecie());
        petExistente.setCor(petDTO.getCor());
        petExistente.setIdade(petDTO.getIdade());
        petExistente.setPeso(petDTO.getPeso());

        if (petDTO.getIdTutor() != null) {
            Tutor tutor = new Tutor();
            tutor.setId(petDTO.getIdTutor());
            petExistente.setTutor(tutor);
        }

        Pet petAtualizado = petRepository.save(petExistente);
        String alerta = petService.gerarAlertaClinico(petAtualizado.getId());
        
        return ResponseEntity.ok(converterParaDTO(petAtualizado, alerta));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um Pet do sistema", description = "Exclui o registro do animal caso ele não possua vínculos ativos em consultas ou prontuários médicos (trava de integridade relacional).")
    public ResponseEntity<Void> deletarPet(@PathVariable Long id) {
        Optional<Pet> petOpt = petRepository.findById(id);
        if (petOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        petRepository.delete(petOpt.get());
        return ResponseEntity.noContent().build();
    }

    private PetDTO converterParaDTO(Pet pet, String alerta) {
        PetDTO dto = new PetDTO();
        dto.setId(pet.getId());
        dto.setNome(pet.getNome());
        dto.setEspecie(pet.getEspecie());
        dto.setCor(pet.getCor());
        dto.setIdade(pet.getIdade());
        dto.setPeso(pet.getPeso());
        dto.setAlertaClinico(alerta);
        
        if (pet.getTutor() != null) {
            dto.setIdTutor(pet.getTutor().getId());
        }
        return dto;
    }
}