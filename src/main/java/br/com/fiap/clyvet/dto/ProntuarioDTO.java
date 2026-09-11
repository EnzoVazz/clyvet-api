package br.com.fiap.clyvet.dto;

import br.com.fiap.clyvet.model.Prontuario;
import java.time.LocalDate;

public class ProntuarioDTO {

    private Long id;
    private String diagnostico;
    private LocalDate dataRegistro;
    private Long idPet;

    public ProntuarioDTO() {
    }

    public ProntuarioDTO(Long id, String diagnostico, LocalDate dataRegistro) {
        this.id = id;
        this.diagnostico = diagnostico;
        this.dataRegistro = dataRegistro;
    }

    public ProntuarioDTO(Prontuario prontuario) {
        this.id = prontuario.getId();
        this.diagnostico = prontuario.getDiagnostico();
        this.dataRegistro = prontuario.getDataRegistro();
        if (prontuario.getPet() != null) {
            this.idPet = prontuario.getPet().getId();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public LocalDate getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; }

    public Long getIdPet() { return idPet; }
    public void setIdPet(Long idPet) { this.idPet = idPet; }
}
