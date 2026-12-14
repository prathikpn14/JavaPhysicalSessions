package Abstraction;

public class B extends A{
	// method1(); - abstract method
	// method2(int x);
	
	//overriding abstract method1()
	public void method1() {
		System.out.println("Implemented method1");
	}
	
	public static void main(String[] args) {
		A obj = new B();
		obj.method1();
		obj.method2(10);
	}
}
