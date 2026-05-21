package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.ConsultaDTO;
import br.com.fiap.clyvet.model.*;
import br.com.fiap.clyvet.repository.ConsultaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/consultas")
@Tag(name = "5. Consultas", description = "Endpoints para agendamento, triagem de emergências e gestão de atendimentos veterinários")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;

    public ConsultaController(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma Consulta por ID", description = "Retorna os detalhes de um agendamento, incluindo os IDs vinculados do Pet, Veterinário, Clínica e Prontuário.")
    public ResponseEntity<ConsultaDTO> buscarConsulta(@PathVariable Long id) {
        Optional<Consulta> consultaOpt = consultaRepository.findById(id);
        if (consultaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ConsultaDTO(consultaOpt.get()));
    }

    @PostMapping
    @Operation(summary = "Agenda uma nova Consulta (Com Inteligência de Triagem)", description = "Realiza o agendamento vinculando todas as pontas do ecossistema. Regra de negócio: se a data da consulta for omitida no envio, o sistema assume que é um atendimento de emergência/imediato e preenche com o horário exato do servidor.")
    public ResponseEntity<ConsultaDTO> cadastrarConsulta(@RequestBody ConsultaDTO dto) {
        Consulta novaConsulta = new Consulta();
        novaConsulta.setStatus(dto.getStatus());
        novaConsulta.setDataConsulta(dto.getDataConsulta() == null ? LocalDateTime.now() : dto.getDataConsulta());

        // Vinculando as chaves estrangeiras a partir dos IDs enviados
        if (dto.getIdVeterinario() != null) {
            Veterinario vet = new Veterinario();
            vet.setId(dto.getIdVeterinario());
            novaConsulta.setVeterinario(vet);
        }
        if (dto.getIdPet() != null) {
            Pet pet = new Pet();
            pet.setId(dto.getIdPet());
            novaConsulta.setPet(pet);
        }
        if (dto.getIdClinica() != null) {
            Clinica clinica = new Clinica();
            clinica.setId(dto.getIdClinica());
            novaConsulta.setClinica(clinica);
        }
        if (dto.getIdProntuario() != null) {
            Prontuario prontuario = new Prontuario();
            prontuario.setId(dto.getIdProntuario());
            novaConsulta.setProntuario(prontuario);
        }

        Consulta consultaSalva = consultaRepository.save(novaConsulta);
        return ResponseEntity.status(201).body(new ConsultaDTO(consultaSalva));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de uma Consulta", description = "Permite reagendar a data do atendimento ou evoluir o status da consulta (ex: de AGENDADA para REALIZADA ou CANCELADA).")
    public ResponseEntity<ConsultaDTO> atualizarConsulta(@PathVariable Long id, @RequestBody ConsultaDTO dto) {
        Optional<Consulta> consultaOpt = consultaRepository.findById(id);
        if (consultaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Consulta consultaExistente = consultaOpt.get();
        consultaExistente.setStatus(dto.getStatus());
        if (dto.getDataConsulta() != null) consultaExistente.setDataConsulta(dto.getDataConsulta());

        Consulta consultaAtualizada = consultaRepository.save(consultaExistente);
        return ResponseEntity.ok(new ConsultaDTO(consultaAtualizada));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma Consulta do sistema", description = "Exclui um registro de agendamento do banco de dados de forma definitiva.")
    public ResponseEntity<Void> deletarConsulta(@PathVariable Long id) {
        Optional<Consulta> consultaOpt = consultaRepository.findById(id);
        if (consultaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        consultaRepository.delete(consultaOpt.get());
        return ResponseEntity.noContent().build();
    }
}