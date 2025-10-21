package com.amazon.utilityjdk.es6.model;

import java.util.List;

public class Zoo {
	private String nome;
	private List<Animale> animali;
	
	public Zoo(String nome, List<Animale> animali) {
		this.nome = nome;
		this.animali = animali;
	}

	public String getNome() {
		return nome;
	}

	public List<Animale> getAnimali() {
		return animali;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setAnimali(List<Animale> animali) {
		this.animali = animali;
	}
}
