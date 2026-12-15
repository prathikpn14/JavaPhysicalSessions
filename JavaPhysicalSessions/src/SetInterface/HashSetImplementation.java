package SetInterface;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class HashSetImplementation {
	/*
	 * HashSet - duplicates not allowed
	 * null values - only 1
	 * order of insertion not maintained
	 * indexing not followed
	 */
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(140);
		hs.add("Hello");
		System.out.println(hs.add('j')); 	//true
		hs.add(false);
		System.out.println(hs.add('j'));	//false
		System.out.println(hs);	//[Hello, false, j, 140]
		
		LinkedHashSet lhs = new LinkedHashSet();
		lhs.add("qwerty");
		lhs.add(345);
		lhs.add('t');
		lhs.add(false);
		lhs.add("Hello");
		System.out.println(lhs); //[qwerty, 345, t, false, Hello]
		lhs.addFirst("jio");
		System.out.println(lhs.getLast());
		lhs.removeFirst();
		System.out.println(lhs);
		
		TreeSet ts = new TreeSet();
		ts.add(90);
		ts.add(80);
		ts.add(30);
		ts.add(770);
		ts.add(8054);
		ts.add(54);
		ts.add(7);
		ts.add(70);
		System.out.println(ts);
		
		ts = new TreeSet();
		ts.add("bye");
		ts.add("abe");
		ts.add("dce");
		ts.add("by");
		
		System.out.println(ts);
		
	}
}
