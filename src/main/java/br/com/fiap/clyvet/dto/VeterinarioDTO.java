package br.com.fiap.clyvet.dto;

import br.com.fiap.clyvet.model.Veterinario;

public class VeterinarioDTO {

    private Long id;
    private String nome;
    private String crmv;
    private String telefone;

    public VeterinarioDTO() {
    }

    public VeterinarioDTO(Long id, String nome, String crmv, String telefone) {
        this.id = id;
        this.nome = nome;
        this.crmv = crmv;
        this.telefone = telefone;
    }

    public VeterinarioDTO(Veterinario veterinario) {
        this.id = veterinario.getId();
        this.nome = veterinario.getNome();
        this.crmv = veterinario.getCrmv();
        this.telefone = veterinario.getTelefone();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCrmv() { return crmv; }
    public void setCrmv(String crmv) { this.crmv = crmv; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}