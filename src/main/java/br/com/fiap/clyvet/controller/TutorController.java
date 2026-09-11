package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.TutorDTO;
import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.repository.TutorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tutores")
@Tag(name = "3. Tutores", description = "Endpoints para gestão dos responsáveis pelos pets")
public class TutorController {

    private final TutorRepository tutorRepository;

    public TutorController(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    @GetMapping
    @Operation(summary = "Lista todos os Tutores", description = "Retorna os responsáveis cadastrados. Usado pelo aplicativo quando o veterinário vincula um pet.")
    public List<TutorDTO> listarTutores() {
        return tutorRepository.findAll().stream()
                .map(TutorDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um Tutor por ID", description = "Retorna os dados cadastrais do responsável pelo animal através do seu identificador único.")
    public ResponseEntity<TutorDTO> buscarTutor(@PathVariable Long id) {
        Optional<Tutor> tutorOpt = tutorRepository.findById(id);
        if (tutorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new TutorDTO(tutorOpt.get()));
    }

    @GetMapping("/cpf/{cpf}")
    @Operation(summary = "Busca um Tutor pelo CPF", description = "Consulta a base de dados utilizando o documento CPF do responsável.")
    public ResponseEntity<TutorDTO> buscarPorCpf(@PathVariable String cpf) {
        Optional<Tutor> tutorOpt = tutorRepository.findByCpf(cpf);
        if (tutorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new TutorDTO(tutorOpt.get()));
    }

    @PostMapping
    @Operation(summary = "Cadastra um novo Tutor", description = "Insere um novo responsável no sistema, gerando um novo ID. É o primeiro passo obrigatório antes de poder cadastrar um Pet.")
    public ResponseEntity<TutorDTO> cadastrarTutor(@RequestBody TutorDTO tutorDTO) {
        Tutor novoTutor = new Tutor();
        novoTutor.setNome(tutorDTO.getNome());
        novoTutor.setCpf(tutorDTO.getCpf());
        novoTutor.setTelefone(tutorDTO.getTelefone());

        Tutor tutorSalvo = tutorRepository.save(novoTutor);
        return ResponseEntity.status(201).body(new TutorDTO(tutorSalvo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um Tutor", description = "Permite editar o nome, CPF ou telefone de um responsável existente a partir do seu ID.")
    public ResponseEntity<TutorDTO> atualizarTutor(@PathVariable Long id, @RequestBody TutorDTO tutorDTO) {
        Optional<Tutor> tutorOpt = tutorRepository.findById(id);
        if (tutorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Tutor tutorExistente = tutorOpt.get();
        tutorExistente.setNome(tutorDTO.getNome());
        tutorExistente.setCpf(tutorDTO.getCpf());
        tutorExistente.setTelefone(tutorDTO.getTelefone());

        Tutor tutorAtualizado = tutorRepository.save(tutorExistente);
        return ResponseEntity.ok(new TutorDTO(tutorAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um Tutor do sistema", description = "Exclui o registro do tutor do banco Oracle. O banco bloqueia a exclusão (Erro 500) por segurança caso ele ainda possua Pets vinculados em seu nome.")
    public ResponseEntity<Void> deletarTutor(@PathVariable Long id) {
        Optional<Tutor> tutorOpt = tutorRepository.findById(id);
        if (tutorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        tutorRepository.delete(tutorOpt.get());
        return ResponseEntity.noContent().build();
    }
}