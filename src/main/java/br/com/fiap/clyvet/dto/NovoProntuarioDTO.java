package br.com.fiap.clyvet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class NovoProntuarioDTO {

    @NotNull(message = "O ID da Consulta é obrigatório.")
    private Long idConsulta;

    @NotNull(message = "O peso do pet é obrigatório.")
    @Positive(message = "O peso deve ser maior que zero.")
    private Double peso;

    @NotBlank(message = "O diagnóstico não pode ficar em branco.")
    private String diagnostico;

    private String prescricao; // Prescrição é opcional

    // Getters e Setters
    public Long getIdConsulta() { return idConsulta; }
    public void setIdConsulta(Long idConsulta) { this.idConsulta = idConsulta; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getPrescricao() { return prescricao; }
    public void setPrescricao(String prescricao) { this.prescricao = prescricao; }
}