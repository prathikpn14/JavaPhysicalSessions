package CollectionSession;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionMethods {
	/*
	 * add(Object o) = add the value
	 * addAll(Collection c) = adds a collection to another collection
	 * remove(Object o) = removes the value
	 * removeAll(Collection c) = removes a collection from another collection
	 * size() = fetches size of collection
	 * contains(Object o) = checks Object o is present in collection
	 * isEmpty() = checks whether collection is Empty
	 */

	public static void main(String[] args) {
		Collection c = new ArrayList();
		
		System.out.println(c.isEmpty());
		//add(Object o)
		c.add(10);
		c.add(true);
		c.add(10.56);
		c.add(true);		//can add duplicates
		c.add(null);		//can add null
		System.out.println(c);
		
		//remove(Object o)
		c.remove(true);
		System.out.println(c);
		
		//size()
		System.out.println(c.size());
		
		//contains(Object o)
		System.out.println(c.contains(10.56));
		
		//isEmpty()
		System.out.println(c.isEmpty());
		
		//create another collection
		Collection c2 = new ArrayList();
		c2.add(345);
		c2.add(false);
		c2.add('p');
		System.out.println(c2);	//[345, false, p]
		
		//addAll(Collection c)
		c.addAll(c2);
		System.out.println(c); //[10,10.56, true, null, 345, false, p]
		
		c.add(345);
		
		c.removeAll(c2);
		System.out.println(c);

//		c2.removeAll(c);
//		System.out.println(c2); //[]
		
		//removeAll(Collection c)
//		c.removeAll(c2);
//		System.out.println(c); //[10, 10.56, true, null]
	}
}
