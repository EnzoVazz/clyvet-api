package br.com.fiap.clyvet.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PRONTUARIO")
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prontuario")
    private Long id;

    @Column(name = "diagnostico", length = 500)
    private String diagnostico;

    @Column(name = "data_registro")
    private LocalDate dataRegistro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pet")
    private Pet pet;

    public Prontuario() {
    }

    public Prontuario(Long id, String diagnostico, LocalDate dataRegistro) {
        this.id = id;
        this.diagnostico = diagnostico;
        this.dataRegistro = dataRegistro;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public LocalDate getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; }

    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
}
