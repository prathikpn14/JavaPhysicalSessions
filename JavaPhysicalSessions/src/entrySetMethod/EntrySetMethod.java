package entrySetMethod;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;


public class EntrySetMethod {
	public static void main(String[] args) {
		Map<Integer,Object> lhm = new TreeMap();
		lhm.put(10, "hello");
		lhm.put(445,56.3f);
		lhm.put(24,'j');
		lhm.put(56768,null);
		System.out.println(lhm);
		
		
		for(Entry<Integer,Object> en :lhm.entrySet() ) {
			System.out.println("key : "+ en.getKey());
			System.out.println("value : "+en.getValue());
		}
		
	}
}
