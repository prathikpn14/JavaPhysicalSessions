package Inheritance;

public class Parent {
	
	private double w = 10.66;
	void m1() {	//non static method
		System.out.println("Parent m1()");
	}
	
	static void Smethod() {
		System.out.println("static parent method -  Smethod");
	}
	
	int x = 10;	//non static global variable
	static String name = "java";
	
	double getW() {
		return w;
	}
}
