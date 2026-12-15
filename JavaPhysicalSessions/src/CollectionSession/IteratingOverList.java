package CollectionSession;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class IteratingOverList {
	public static void main(String[] args) {
		LinkedList li = new LinkedList();
		li.add("Hi");
		li.add(200);
		li.add(false);
		li.add("Byee");
		li.add('l');
		
		System.out.println("===========For each==================");
		for(Object o:li) {
			System.out.println(o);
		}
		
		System.out.println();
		System.out.println("================Iterator==============");
		Iterator it = li.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
									//	0   1    2    3   4
		System.out.println();	//li = [Hi,200,false,Byee,l]
		System.out.println("================ListIterator==============");
		ListIterator litr =li.listIterator(1);	//forward from specific index value
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		
		System.out.println();
		litr = li.listIterator(3);	//reverse from specific index value
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		
		
		System.out.println();
		System.out.println("=================For Loop=================");
		for(int i = 0 ; i < li.size() ; i++) {
			System.out.println(li.get(i));
		}
	}
}
