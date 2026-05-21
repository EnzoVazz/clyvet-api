package br.com.fiap.clyvet.dto;

public class PetDTO {

    private Long id;
    private String nome;
    private String especie;
    private String cor;
    private Integer idade;
    private Double peso;
    private Long idTutor;
    private String alertaClinico; 

    public PetDTO() {
    }

    // --- Getters e Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Long getIdTutor() { return idTutor; }
    public void setIdTutor(Long idTutor) { this.idTutor = idTutor; }

    public String getAlertaClinico() { return alertaClinico; }
    public void setAlertaClinico(String alertaClinico) { this.alertaClinico = alertaClinico; }
}