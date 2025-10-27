package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_ usuario")
public class projetoBeanValidation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotNull
	@NotBlank(message = "nome não pode ser nulo ou vazio")
	private String nome;
	
	@NotNull
	@NotBlank
	@Size(min=8, max=10, message="minimo de 8 caracteres")
	private String senha;
	
	@NotNull
	@NotBlank
	@Email(message="Informe o emial corretamente")
	private String email;

	public projetoBeanValidation(long id, @NotNull @NotBlank(message = "nome não pode ser nulo ou vazio") String nome,
			@NotNull @NotBlank @Size(min = 8, max=10, message = "minimo de 8 caracteres") String senha,
			@NotNull @NotBlank @Email(message = "Informe o emial corretamente") String email) {
		this.id = id;
		this.nome = nome;
		this.senha = senha;
		this.email = email;
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
