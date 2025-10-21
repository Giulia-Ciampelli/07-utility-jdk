package com.amazon.utilityjdk.es7.ui;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMap {

	public static void main(String[] args) {

		try {
			Map<Integer, String> nomi = new HashMap<Integer, String>();
			nomi.put(-16, "Mario"); // la chiave dev'essere univoca
			nomi.put(-16, "Giovanni"); // fa un update
			nomi.put(27, "Laura");
			nomi.put(2, "Anna");
			nomi.put(18, "Francesco");
			String s = nomi.get(27);
			String s2 = nomi.get(28);
			System.out.println(nomi.size());
			nomi.remove(18);
			nomi.remove(19);
			boolean b1 = nomi.containsKey(2);
			b1 = nomi.containsValue("Laura");
			Set<Integer> chiavi = nomi.keySet();
			
			for (Integer chiave : chiavi) {
				System.out.println(nomi.get(chiave));
			}
			
			Set<Entry<Integer, String>> coppie = nomi.entrySet();
			
			for (Entry<Integer, String> coppia : coppie) {
				System.out.println(coppia.getKey() + " " + coppia.getValue());
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
