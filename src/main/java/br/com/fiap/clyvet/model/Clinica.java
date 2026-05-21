package br.com.fiap.clyvet.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CLINICA")
public class Clinica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_clinica")
	private Long id;

	@Column(name = "nome", nullable = false, length = 100)
	private String nome;

	@Column(name = "cnpj", nullable = false, unique = true, length = 20)
	private String cnpj;

	@Column(name = "logradouro", length = 200)
	private String logradouro;

	// --- Construtor Vazio ---
	public Clinica() {
	}

	// --- Construtor Cheio ---
	public Clinica(Long id, String nome, String cnpj, String logradouro) {
		this.id = id;
		this.nome = nome;
		this.cnpj = cnpj;
		this.logradouro = logradouro;
	}

	// --- Getters e Setters ---
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
}