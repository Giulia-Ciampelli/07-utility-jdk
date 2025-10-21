package com.amazon.utilityjdk.es5.ui;

import com.amazon.utilityjdk.es5.model.Persona;

public class TestArray {

	public static void main(String[] args) {

		try {
			int[] arr = new int[5];
			Integer[] arr2 = new Integer[5];
			String[] str = {"Mario", "Giovanna", "Luca", "Anna"};
			System.out.println(str[1]);
			str[2] = "Franco";
			System.out.println(str[3].toUpperCase());

			try {
				System.out.println(str[4]);
			}
			catch (Exception e) {
				e.printStackTrace();
			}

			Persona[] p = new Persona[3];

			try {
				p[0].setNome("Luigi");
			}
			catch (Exception e) {
				e.printStackTrace();
			}

			p[0] = new Persona("Luigi", "Rossi");
			System.out.println(p[0].getNome());
			System.out.println(p[0]);

			Persona[] p2 = {new Persona("Eva", "Bianchi"), new Persona("Andrea", "Verdi")};
			p2[0].setNome("Claudia");

			for (int i = 0; i < str.length; i++) {
				System.out.println(str[i]);
			}

			for (String n : str) {
				System.out.println(n);
			}

			for (int i = 0; i < p2.length; i++) {
				System.out.println(p2[i].getNome().toUpperCase());
			}

			for (Persona persona : p2) {
				System.out.println(persona.getCognome().toUpperCase());
			}

			String[][] str2 = new String[3][2];
			str2[1][1] = "Gianni";
			str2[0][1] = "Luisa";
			str2[2][0] = "Andrea";

			// per le matrici dobbiamo stampare con for innestati
			// for esterno: colonna
			// for interno: riga
			for (int i = 0; i < str2.length; i++) {

				for (int j = 0; j < str2[i].length; j++) {
					System.out.print(str2[i][j] + " ");
				}
				System.out.println();
			}

			String[][] str3 = {
					{"Carlo", "Anna"},
					{"Mario", "Eva"},
					{"Andrea", "Claudio"}
			};

			for (String[] strings : str3) {
				
				for (String strings2 : strings) {
					System.out.println(strings2 + " ");
				}
				System.out.println();
			}

			System.out.println("Programma terminato");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
