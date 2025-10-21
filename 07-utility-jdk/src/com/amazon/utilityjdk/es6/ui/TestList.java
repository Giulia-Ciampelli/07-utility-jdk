package com.amazon.utilityjdk.es6.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import com.amazon.utilityjdk.es6.model.Animale;
import com.amazon.utilityjdk.es6.model.Zoo;

public class TestList {

	public static void main(String[] args) {

		try {
			List<String> nomi = new ArrayList<String>();
			System.out.println(nomi.size());
			nomi.add("Mario");
			nomi.add("Andrea");
			nomi.add("Anna");
			nomi.add("Marco");
			nomi.add(1, "Claudio");
			
			try {
				nomi.add(6, "x");
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			
			String s = nomi.get(3);
			System.out.println(s);
			
			try {
				nomi.get(7);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			
			boolean b = nomi.contains("Anna");
			b = nomi.contains("anna");
			nomi.remove("Claudio");
			
			for (int i = 0; i < nomi.size(); i++) {
				System.out.println(nomi.get(i));
			}

			for (String nome : nomi) {
				System.out.println(nome);
			}
			
			List<Animale> animali = new ArrayList<Animale>();
			animali.add(new Animale("nome1", "razza1"));
			animali.add(new Animale("nome2", "razza2"));
			animali.add(new Animale("nome3", "razza3"));
			animali.add(0, new Animale("nome4", "razza4"));
			Animale a = animali.get(2);
			System.out.println(a);
			b = animali.contains(new Animale("nome2", "razza2")); // perchè new? Perchè arriva dall'utente: però darà false anche se c'è, se non facciamo l'override di equals e hashCode
			animali.remove(new Animale("nome2", "razza2")); // anche qua, non lo rimuove senza override sul model
			
			List<String> nomi2 = Arrays.asList("Mario", "Andrea", "Anna"); // ATTENZIONE: lista bloccata se chiamata così, non si può aggiungere o rimuovere roba
			List<Animale> animali2 = Arrays.asList(new Animale("leoneA", "leone"), new Animale("tigreA", "tigre"));
			
			Iterator<String> itnomi2 = nomi2.iterator();
			
			while (itnomi2.hasNext()) {
				String x = itnomi2.next();
				System.out.println(x);
			}
			
			Iterator<Animale> itanimali2 = animali2.iterator();
			
			while (itanimali2.hasNext()) {
				Animale y = (Animale) itanimali2.next();
				System.out.println(y);
			}
			
			Zoo z = new Zoo("nomezoo", animali);
			z.getAnimali().add(new Animale("anim1", "razza5"));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
