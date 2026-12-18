package CollectionsClass;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ImplementingCollectionsClass {
	public static void main(String[] args) {
		List<String> li = new ArrayList<String>();
		li.add("Hello");
		li.add("hii");
		li.add("Byee");
		
		
		Collections.sort(li);
		System.out.println(li);
		Collections.reverse(li);
		System.out.println(li);
	}
}
