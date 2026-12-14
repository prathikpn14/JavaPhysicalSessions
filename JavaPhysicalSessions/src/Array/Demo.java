package Array;

public class Demo {
	void m1(Object x) {
		if((Integer)x>(Integer)1 && (Integer)x<(Integer)10)
			System.out.println("This is integer");
		else if((Character)x>='a' && (Character)x<='z' || (Character)x>='A' && (Character)x<='Z')
		{
			System.out.println("This is character");
		}
	}
}
