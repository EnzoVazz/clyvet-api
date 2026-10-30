package br.com.fiap.clyvet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class NovoPetDTO {

    @NotBlank(message = "Informe o nome do pet.")
    @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres.")
    private String nome;

    @NotBlank(message = "Informe a espécie.")
    @Size(max = 50, message = "A espécie pode ter no máximo 50 caracteres.")
    private String especie;

    @Size(max = 30, message = "A cor pode ter no máximo 30 caracteres.")
    private String cor;

    @NotNull(message = "Informe a idade.")
    @Min(value = 0, message = "A idade não pode ser negativa.")
    private Integer idade;

    @Positive(message = "O peso precisa ser maior que zero.")
    private Double peso;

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
}
