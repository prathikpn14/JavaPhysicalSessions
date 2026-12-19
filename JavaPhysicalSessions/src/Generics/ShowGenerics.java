package Generics;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

public class ShowGenerics {
	public static void main(String[] args) {
		Set<Integer> hs = new HashSet<Integer>();
		hs.add(10);
		hs.add(45);
		hs.add(30);
		System.out.println(hs);
		
		LinkedList<String> ll =  new LinkedList();
		ll.add("hello");
		ll.add("adidas");
		System.out.println(ll);
		
		Map<String,Boolean> m = new LinkedHashMap<String,Boolean>();
		m.put("Sundar", true);
		m.put("Sujata", false);
		m.put("gururaj", true);
		System.out.println(m);
	}
}
