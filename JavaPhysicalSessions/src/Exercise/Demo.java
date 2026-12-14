package Exercise;

public class Demo {
	void m1(Object x) {  //x=10
		if(x instanceof Integer)
			System.out.println("This is Integer");
		else if(x instanceof String)
			System.out.println("this is String");
		else if(x instanceof Boolean)
			System.out.println("This is Boolean");
		else if(x instanceof Character)
			System.out.println("This is Character");
	}
}
