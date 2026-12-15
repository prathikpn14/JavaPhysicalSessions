package ImplementingMapInterface;

import java.util.TreeMap;

public class TreeMapImplementation {
	public static void main(String[] args) {
		TreeMap tm = new TreeMap();
		tm.put(10, "Hello");
		tm.put(458, 's');
		tm.put(8989, 4663);
		tm.put(5, false);
		tm.put(789, "Hello");
		System.out.println(tm);
	}
}
