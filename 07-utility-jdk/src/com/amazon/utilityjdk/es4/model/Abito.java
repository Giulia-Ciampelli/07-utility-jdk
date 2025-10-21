package com.amazon.utilityjdk.es4.model;

public class Abito {
	private String nome;
	private Stagione stagione;
	
	public Abito(String nome, Stagione stagione) {
		super();
		this.nome = nome;
		this.stagione = stagione;
	}

	public String getNome() {
		return nome;
	}

	public Stagione getStagione() {
		return stagione;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setStagione(Stagione stagione) {
		this.stagione = stagione;
	}

	@Override
	public String toString() {
		return "Nome abito: " + nome + "; Stagione: " + stagione; // stagione convertita da enum a stringa
	}
}
