package Inheritance;

public class Child extends Parent{
	//m1()  - from Parent
	//Smethod() - static from Parent
	//int x = 10;	- from Parent
	// w = 10.66
	//getW()
	
	int y = 20;		//non static global variable
	
	final boolean b = true;
	
	final void m3() {
		System.out.println("final child method");
	}
	
	public static void main(String[] args) {
		Child c = new Child();
		c.m1();
		System.out.println(c.x);
		System.out.println(c.y);
		
		Parent p = new Parent();
		p.m1();
		System.out.println(p.x);
//		System.out.println(p.y);
		
		Smethod();
		System.out.println(name);
		System.out.println(c.getW());
		
	}
	
}
