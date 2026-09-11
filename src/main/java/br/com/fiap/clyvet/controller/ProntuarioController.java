package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.ProntuarioDTO;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Prontuario;
import br.com.fiap.clyvet.repository.PetRepository;
import br.com.fiap.clyvet.repository.ProntuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prontuarios")
@Tag(name = "4. Prontuários", description = "Endpoints para registro e acompanhamento do histórico longitudinal de saúde do animal")
public class ProntuarioController {

    private final ProntuarioRepository prontuarioRepository;
    private final PetRepository petRepository;

    public ProntuarioController(ProntuarioRepository prontuarioRepository, PetRepository petRepository) {
        this.prontuarioRepository = prontuarioRepository;
        this.petRepository = petRepository;
    }

    @GetMapping
    @Transactional(readOnly = true)
    @Operation(summary = "Lista todos os Prontuários", description = "Retorna o histórico clínico completo. Usado pelo aplicativo mobile.")
    public List<ProntuarioDTO> listarProntuarios() {
        return prontuarioRepository.findAllWithPet().stream()
                .map(ProntuarioDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    @Operation(summary = "Busca um Prontuário por ID", description = "Recupera os detalhes de um registro médico específico, permitindo o acompanhamento da evolução clínica do paciente.")
    public ResponseEntity<ProntuarioDTO> buscarProntuario(@PathVariable Long id) {
        Optional<Prontuario> prontuarioOpt = prontuarioRepository.findByIdWithPet(id);
        if (prontuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ProntuarioDTO(prontuarioOpt.get()));
    }

    @PostMapping
    @Transactional
    @Operation(summary = "Adiciona um novo registro ao Prontuário Médico", description = "Insere um novo diagnóstico no histórico contínuo do paciente. Possui regra de negócio autônoma: caso a data do registro seja omitida no envio, o sistema assume automaticamente a data atual (hoje).")
    public ResponseEntity<ProntuarioDTO> cadastrarProntuario(@RequestBody ProntuarioDTO prontuarioDTO) {
        Prontuario novoProntuario = new Prontuario();
        novoProntuario.setDiagnostico(prontuarioDTO.getDiagnostico());

        if (prontuarioDTO.getDataRegistro() == null) {
            novoProntuario.setDataRegistro(LocalDate.now());
        } else {
            novoProntuario.setDataRegistro(prontuarioDTO.getDataRegistro());
        }

        vincularPet(novoProntuario, prontuarioDTO.getIdPet());

        Prontuario prontuarioSalvo = prontuarioRepository.save(novoProntuario);
        return ResponseEntity.status(201).body(new ProntuarioDTO(prontuarioSalvo));
    }

    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Atualiza os dados de um Prontuário", description = "Permite editar o texto do diagnóstico ou a data de um registro médico já existente no histórico.")
    public ResponseEntity<ProntuarioDTO> atualizarProntuario(@PathVariable Long id, @RequestBody ProntuarioDTO prontuarioDTO) {
        Optional<Prontuario> prontuarioOpt = prontuarioRepository.findById(id);
        if (prontuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Prontuario prontuarioExistente = prontuarioOpt.get();
        prontuarioExistente.setDiagnostico(prontuarioDTO.getDiagnostico());
        if (prontuarioDTO.getDataRegistro() != null) {
            prontuarioExistente.setDataRegistro(prontuarioDTO.getDataRegistro());
        }
        vincularPet(prontuarioExistente, prontuarioDTO.getIdPet());

        Prontuario prontuarioAtualizado = prontuarioRepository.save(prontuarioExistente);
        return ResponseEntity.ok(new ProntuarioDTO(prontuarioAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um Prontuário do sistema", description = "Exclui permanentemente um registro específico do histórico de saúde.")
    public ResponseEntity<Void> deletarProntuario(@PathVariable Long id) {
        Optional<Prontuario> prontuarioOpt = prontuarioRepository.findById(id);
        if (prontuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        prontuarioRepository.delete(prontuarioOpt.get());
        return ResponseEntity.noContent().build();
    }

    private void vincularPet(Prontuario prontuario, Long idPet) {
        if (idPet == null) {
            prontuario.setPet(null);
            return;
        }
        Pet pet = petRepository.findById(idPet)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pet não encontrado"));
        prontuario.setPet(pet);
    }
}
