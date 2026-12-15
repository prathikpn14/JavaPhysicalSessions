package ImplementingMapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class MapInterfaceMethods {
	/*
	 * Map is an interface which can be used to store data in the form 
	 * of key value pairs.
	 * Key cant be duplicate, values can be duplicate.
	 * Key and values can be homogeneous or heterogeneous.
	 * To perform CRUD operations we use inbuilt methods.
	 */
	public static void main(String[] args) {
		//Hashmap doesnt follow order of insertion
		Map hm = new LinkedHashMap();
		
		//put(key,value) = used to add key value pair into map.
		// if we use duplicate key, particular value will get reinitialized.
		hm.put(35,"Hello");
		hm.put(true,45.67);
		hm.put('s',7.89f);
		hm.put(78.6, false);
		hm.put(null,"hiii");
		hm.put(35,"Hellooo");
		hm.put("orange", null);
		
		System.out.println(hm);
		
		//remove(key) = removes specific key value pair.
		hm.remove('s');
		System.out.println(hm);
		
		//get(key) = fetch the value based on key.
		System.out.println(hm.get("byeee"));  //"hiii"
		
		//containsKey(key) and containsValue(value)
		System.out.println(hm.containsKey(35));
		System.out.println(hm.containsValue(45.67));
		
		//isEmpty() and size()
		System.out.println(hm.isEmpty());
		System.out.println(hm.size());
		
		//keySet() and values()
		System.out.println(hm.keySet());
		System.out.println(hm.values());
		
		//create another Map
		Map hm2 = new HashMap();
		hm2.put(23, 'k');
		hm2.put("goa", 'k');
		hm2.put('d', 'k');
		System.out.println(hm2);
		
		System.out.println("Before putAll() : "+hm);
		//putAll(Map) = adding one map in another map
		hm.putAll(hm2);
		System.out.println("After putAll() : "+hm);
		
		//clear()
		hm.clear();
		System.out.println(hm);
	}
}
