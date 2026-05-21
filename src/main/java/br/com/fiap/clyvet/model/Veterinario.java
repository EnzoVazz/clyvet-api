package br.com.fiap.clyvet.model;

import jakarta.persistence.*;

@Entity
@Table(name = "VETERINARIO")
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_veterinario")
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "crmv", nullable = false, unique = true, length = 20)
    private String crmv;

    @Column(name = "telefone", length = 20)
    private String telefone;

    // --- Construtor Vazio ---
    public Veterinario() {
    }

    // --- Construtor Cheio ---
    public Veterinario(Long id, String nome, String crmv, String telefone) {
        this.id = id;
        this.nome = nome;
        this.crmv = crmv;
        this.telefone = telefone;
    }

    // --- Getters e Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCrmv() { return crmv; }
    public void setCrmv(String crmv) { this.crmv = crmv; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}