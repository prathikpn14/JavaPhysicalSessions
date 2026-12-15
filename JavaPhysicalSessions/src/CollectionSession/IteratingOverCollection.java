package CollectionSession;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class IteratingOverCollection {
	public static void main(String[] args) {
		List li = new ArrayList();
		li.add(10);
		li.add("Hello");
		li.add(true);
		li.add(89.4);
		li.add('g');
		System.out.println(li);
		
		System.out.println("============List-Iterator=============");
//		ListIterator lit = li.listIterator();
//		while(lit.hasNext()) {
//			System.out.println(lit.next());
//		}
//		System.out.println();
//		while(lit.hasPrevious()) {
//			System.out.println(lit.previous());
//		}
//												// 0     1      2    3    4
		ListIterator lit2 = li.listIterator(2);	//[10, Hello, true, 89.4, g]
//		while(lit2.hasPrevious())
//		{
//			System.out.println(lit2.previous());
//		}
		//System.out.println(lit2.previous());
		System.out.println(lit2.next());
	}
}
