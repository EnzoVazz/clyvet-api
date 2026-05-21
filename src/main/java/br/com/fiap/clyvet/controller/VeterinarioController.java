package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.VeterinarioDTO;
import br.com.fiap.clyvet.model.Veterinario;
import br.com.fiap.clyvet.repository.VeterinarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Optional;

@RestController
@RequestMapping("/api/veterinarios")
@Tag(name = "2. Veterinários", description = "Endpoints para gestão do corpo médico veterinário atuante no ecossistema digital")
public class VeterinarioController {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioController(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um Veterinário por ID", description = "Retorna os dados cadastrais do médico veterinário através do seu identificador numérico único.")
    public ResponseEntity<VeterinarioDTO> buscarVeterinario(@PathVariable Long id) {
        Optional<Veterinario> vetOpt = veterinarioRepository.findById(id);
        if (vetOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new VeterinarioDTO(vetOpt.get()));
    }

    @GetMapping("/crmv/{crmv}")
    @Operation(summary = "Busca um Veterinário pelo CRMV", description = "Consulta a base de dados utilizando o número do registro profissional do conselho de medicina veterinária.")
    public ResponseEntity<VeterinarioDTO> buscarPorCrmv(@PathVariable String crmv) {
        Optional<Veterinario> vetOpt = veterinarioRepository.findByCrmv(crmv);
        if (vetOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new VeterinarioDTO(vetOpt.get()));
    }

    @PostMapping
    @Operation(summary = "Cadastra um novo Veterinário", description = "Insere um novo profissional de saúde no sistema, persistindo suas informações básicas e gerando um novo ID.")
    public ResponseEntity<VeterinarioDTO> cadastrarVeterinario(@RequestBody VeterinarioDTO veterinarioDTO) {
        Veterinario novoVet = new Veterinario();
        novoVet.setNome(veterinarioDTO.getNome());
        novoVet.setCrmv(veterinarioDTO.getCrmv());
        novoVet.setTelefone(veterinarioDTO.getTelefone());

        Veterinario vetSalvo = veterinarioRepository.save(novoVet);
        return ResponseEntity.status(201).body(new VeterinarioDTO(vetSalvo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um Veterinário", description = "Permite editar o nome, CRMV ou telefone de um profissional existente a partir do seu identificador ID.")
    public ResponseEntity<VeterinarioDTO> atualizarVeterinario(@PathVariable Long id, @RequestBody VeterinarioDTO veterinarioDTO) {
        Optional<Veterinario> vetOpt = veterinarioRepository.findById(id);
        if (vetOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Veterinario vetExistente = vetOpt.get();
        vetExistente.setNome(veterinarioDTO.getNome());
        vetExistente.setCrmv(veterinarioDTO.getCrmv());
        vetExistente.setTelefone(veterinarioDTO.getTelefone());

        Veterinario vetAtualizado = veterinarioRepository.save(vetExistente);
        return ResponseEntity.ok(new VeterinarioDTO(vetAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um Veterinário do sistema", description = "Exclui o registro do médico do banco Oracle, desde que ele não possua consultas históricas vinculadas.")
    public ResponseEntity<Void> deletarVeterinario(@PathVariable Long id) {
        Optional<Veterinario> vetOpt = veterinarioRepository.findById(id);
        if (vetOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        veterinarioRepository.delete(vetOpt.get());
        return ResponseEntity.noContent().build();
    }
}