package com.amazon.utilityjdk.es1.ui;

import java.util.Scanner;

public class TestInteger {

	public static void main(String[] args) {
		
		try (Scanner scan = new Scanner(System.in)) {
			int prim = 10;
			Integer obj = prim; // autoboxing, auto metodo statico Integer.valueOf()
			obj = 11; // autoboxing, auto metodo statico Integer.valueOf()
			Integer obj2 = 10; // autoboxing, auto metodo statico Integer.valueOf()
			prim = obj; // automatico obj.intValue()
			test(prim);
			prim = getNumber(scan);
			System.out.println(prim);
			System.out.println("Programma terminato");
			
		}
		catch (Exception e) {
			e.printStackTrace(); // ATTENZIONE: mai lasciare un catch vuoto!
		}
	}

	private static void test(Integer x) {
		System.out.println(x);
	}
	
	private static int getNumber(Scanner scan) {
		while (true) {
			System.out.println("Inserire un numero");
			String x = scan.nextLine();
			
			try {
				return Integer.parseInt(x);
			}
			catch (Exception e) {
				System.err.println("Attenzione, inserire un numero");
			}
		}
	}
}
