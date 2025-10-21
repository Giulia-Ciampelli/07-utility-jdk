package com.amazon.utilityjdk.es8.utils;

import java.util.Comparator;

import com.amazon.utilityjdk.es8.model.Persona;

public class ComparatorByName implements Comparator<Persona> {

	@Override
	public int compare(Persona o1, Persona o2) {
		return o1.getNome().compareTo(o2.getNome());
	}

}
