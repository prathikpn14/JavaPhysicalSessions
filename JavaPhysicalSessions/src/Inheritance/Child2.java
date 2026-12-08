package Inheritance;

public class Child2 extends Child{
	public static void main(String[] args) {
		Child2 c2 = new Child2();
		c2.m1();
		System.out.println(c2.x);
		System.out.println(c2.y);
		
		Smethod();
		c2.m3();
		
		System.out.println(c2.b);
	}
}
