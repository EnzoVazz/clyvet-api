package br.com.fiap.clyvet.dto;

import br.com.fiap.clyvet.model.Clinica;

public class ClinicaDTO {

    private Long id;
    private String nome;
    private String cnpj;
    private String logradouro;

    public ClinicaDTO() {
    }

    public ClinicaDTO(Long id, String nome, String cnpj, String logradouro) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.logradouro = logradouro;
    }

    
    public ClinicaDTO(Clinica clinica) {
        this.id = clinica.getId();
        this.nome = clinica.getNome();
        this.cnpj = clinica.getCnpj();
        this.logradouro = clinica.getLogradouro();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
}