package com.amazon.utilityjdk.es7.ui;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class EsempioHashMap {

	public static void main(String[] args) {

		try {
			Set<String> nomi = new HashSet<String>();
			nomi.add("Mario");
			nomi.add("Mario"); // con un duplicato, si avrà solo uno dei due elementi (Set non permette duplicati)
			nomi.add("Claudia");
			nomi.add("Laura");
			nomi.add("Stefano");
			System.out.println(nomi.size());
			boolean b = nomi.contains("Claudia");
			nomi.remove("claudia");
			nomi.remove("Claudia");
			
			for (String nome : nomi) {
				System.out.println(nome);
			}
			
			Iterator<String> nomiit = nomi.iterator();
			
			while (nomiit.hasNext()) {
				String nome = (String) nomiit.next();
				System.out.println(nome);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
