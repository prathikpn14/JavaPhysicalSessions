package CollectionSession;

import java.util.ArrayList;
import java.util.Collection;

public class ExerciseRemoveRemoveAll {
	public static void main(String[] args) {
		//collection c
		Collection c = new ArrayList();
		c.add(10);
		c.add(null);
		c.add(true);
		c.add(null);
		System.out.println("Before remove : "+c);
		
		//collection c1
		Collection c1 = new ArrayList();
		c1.add(null);
		
//		c.removeAll(c1);
//		System.out.println(c);
		
		c.remove(null);
		System.out.println(c);

	}
}
