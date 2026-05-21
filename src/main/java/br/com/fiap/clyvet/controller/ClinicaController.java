package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.ClinicaDTO;
import br.com.fiap.clyvet.model.Clinica;
import br.com.fiap.clyvet.repository.ClinicaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Optional;

@RestController
@RequestMapping("/api/clinicas")
@Tag(name = "6. Clínicas", description = "Endpoints para gestão das unidades de atendimento e infraestrutura física")
public class ClinicaController {

    private final ClinicaRepository clinicaRepository;

    public ClinicaController(ClinicaRepository clinicaRepository) {
        this.clinicaRepository = clinicaRepository;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma Clínica por ID", description = "Retorna os dados cadastrais da unidade de atendimento através do seu identificador numérico único.")
    public ResponseEntity<ClinicaDTO> buscarClinica(@PathVariable Long id) {
        Optional<Clinica> clinicaOpt = clinicaRepository.findById(id);
        if (clinicaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ClinicaDTO(clinicaOpt.get()));
    }

    @GetMapping("/busca-cnpj")
    @Operation(summary = "Busca uma Clínica pelo CNPJ", description = "Consulta a base de dados utilizando o documento CNPJ. Os caracteres especiais (como a barra) serão tratados com segurança via Query Parameter.")
    public ResponseEntity<ClinicaDTO> buscarPorCnpj(@RequestParam String cnpj) {
        Optional<Clinica> clinicaOpt = clinicaRepository.findByCnpj(cnpj);
        if (clinicaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ClinicaDTO(clinicaOpt.get()));
    }

    @PostMapping
    @Operation(summary = "Cadastra uma nova Clínica", description = "Insere uma nova unidade de atendimento no sistema, permitindo que ela seja vinculada a futuras consultas do ecossistema Clyvo.")
    public ResponseEntity<ClinicaDTO> cadastrarClinica(@RequestBody ClinicaDTO clinicaDTO) {
        Clinica novaClinica = new Clinica();
        novaClinica.setNome(clinicaDTO.getNome());
        novaClinica.setCnpj(clinicaDTO.getCnpj());
        novaClinica.setLogradouro(clinicaDTO.getLogradouro());

        Clinica clinicaSalva = clinicaRepository.save(novaClinica);
        return ResponseEntity.status(201).body(new ClinicaDTO(clinicaSalva));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de uma Clínica", description = "Permite editar o nome, CNPJ ou endereço (logradouro) de uma clínica existente a partir do seu ID.")
    public ResponseEntity<ClinicaDTO> atualizarClinica(@PathVariable Long id, @RequestBody ClinicaDTO clinicaDTO) {
        Optional<Clinica> clinicaOpt = clinicaRepository.findById(id);
        if (clinicaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Clinica clinicaExistente = clinicaOpt.get();
        clinicaExistente.setNome(clinicaDTO.getNome());
        clinicaExistente.setCnpj(clinicaDTO.getCnpj());
        clinicaExistente.setLogradouro(clinicaDTO.getLogradouro());

        Clinica clinicaAtualizada = clinicaRepository.save(clinicaExistente);
        return ResponseEntity.ok(new ClinicaDTO(clinicaAtualizada));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma Clínica do sistema", description = "Exclui o registro da clínica do banco de dados Oracle. A exclusão será bloqueada (Erro 500) por segurança relacional caso existam consultas atreladas a esta unidade.")
    public ResponseEntity<Void> deletarClinica(@PathVariable Long id) {
        Optional<Clinica> clinicaOpt = clinicaRepository.findById(id);
        if (clinicaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        clinicaRepository.delete(clinicaOpt.get());
        return ResponseEntity.noContent().build();
    }
}