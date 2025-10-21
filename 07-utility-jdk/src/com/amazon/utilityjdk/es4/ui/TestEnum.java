package com.amazon.utilityjdk.es4.ui;

import com.amazon.utilityjdk.es4.model.Abito;
import com.amazon.utilityjdk.es4.model.Stagione;

public class TestEnum {

	public static void main(String[] args) {
		
		try {
			
			// perchè usare un enum invece di stringhe? Perchè non si sa mai cosa potrebbe immettere l'utente
			Stagione s = Stagione.AUTUNNO;
			System.out.println(s);
			System.out.println(s.ordinal());
			Abito a = new Abito("giacca", s);
			System.out.println(a);
			String nome = "gonna";
			String st = "ESTATE"; // meglio metterla in un try-catch
			Stagione st2 = Stagione.valueOf(st); // meglio metterla in un try-catch
			Abito b = new Abito(nome, st2);
			System.out.println(b);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
