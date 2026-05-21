package br.com.fiap.clyvet.dto;

import br.com.fiap.clyvet.model.Consulta;
import java.time.LocalDateTime;

public class ConsultaDTO {

    private Long id;
    private Long idVeterinario;
    private Long idPet;
    private Long idClinica;
    private Long idProntuario;
    private LocalDateTime dataConsulta;
    private String status;

    public ConsultaDTO() {
    }

    // Construtor que recebe a entidade e extrai apenas os IDs
    public ConsultaDTO(Consulta consulta) {
        this.id = consulta.getId();
        this.dataConsulta = consulta.getDataConsulta();
        this.status = consulta.getStatus();
        
        if (consulta.getVeterinario() != null) this.idVeterinario = consulta.getVeterinario().getId();
        if (consulta.getPet() != null) this.idPet = consulta.getPet().getId();
        if (consulta.getClinica() != null) this.idClinica = consulta.getClinica().getId();
        if (consulta.getProntuario() != null) this.idProntuario = consulta.getProntuario().getId();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getIdVeterinario() { return idVeterinario; }
    public void setIdVeterinario(Long idVeterinario) { this.idVeterinario = idVeterinario; }
    
    public Long getIdPet() { return idPet; }
    public void setIdPet(Long idPet) { this.idPet = idPet; }
    
    public Long getIdClinica() { return idClinica; }
    public void setIdClinica(Long idClinica) { this.idClinica = idClinica; }
    
    public Long getIdProntuario() { return idProntuario; }
    public void setIdProntuario(Long idProntuario) { this.idProntuario = idProntuario; }
    
    public LocalDateTime getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(LocalDateTime dataConsulta) { this.dataConsulta = dataConsulta; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}