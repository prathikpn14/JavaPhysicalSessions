package CollectionSession;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListMethods {
	/*
	 * add(int index,Object o)
	 * addAll ( int index , Collection c)
	 * remove(int index)
	 * removeAll(int index , Collection c)
	 * get(index)
	 * addFirst(Object o)
	 * addLast(Object o)
	 * removeFirst()
	 * removeLast()
	 * getFirst()
	 * getLast()
	 */
	public static void main(String[] args) {
		List li = new ArrayList();
		li.add(24.24);
		li.add("Hello");
		li.add(90);
		System.out.println(li);
		
		//add(int index,Object o)
		li.add(1,true);
		System.out.println(li);
		
		//remove(int index)
		li.remove(li.size()-1);	//removing lastindex value
		System.out.println(li);
		
		//get(index)
		System.out.println(li.get(2));
		
		li.add(false);
		li.add(12);
		
		//addFirst(Object) and addLast(Object)
		li.addFirst("bye");
		li.addLast(456);
		System.out.println(li);
		
		//removeFirst() and removeLast()
		System.out.println(li.removeFirst());
		System.out.println(li.removeLast());
		
		//getFirst() and getLast()
		System.out.println(li.getFirst());
		System.out.println(li.getLast());
		
		//create another collection
		List li2 = new ArrayList();
		li2.add(9);
		li2.add(false);
		li2.add("Hii");
		System.out.println(li);		//[24.24, true, Hello, false, 12]
		System.out.println(li2);	//[9, false, Hii]
		
		//addAll(int index,Col c)
		li.addAll(2,li2);
		System.out.println(li); //[24.24, true, 9, false, Hii, Hello, false, 12]
		
		System.out.println("============Iterating==================");
		System.out.println("---------------Using for each ---------------------");
		for(Object o:li)
		{
			System.out.println(o);
		}
		System.out.println("---------------Using interator()-------------------");
		Iterator it = li.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}
}
