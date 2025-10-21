package com.amazon.utilityjdk.es5.ui;

import com.amazon.utilityjdk.es5.model.Corso;
import com.amazon.utilityjdk.es5.model.Persona;

public class TestCorso {

	public static void main(String[] args) {

		try {
			Persona[] studenti = {new Persona("Mario", "Rossi"), new Persona("Anna", "Verdi")};
			Corso corso = new Corso("Pippo", "Java", studenti);
			System.out.println(corso.getStudenti()[1].getNome());
			printStudenti(corso);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void printStudenti(Corso corso) {
		
		for (Persona p : corso.getStudenti()) {
			System.out.println(p);
		}
	}
}
