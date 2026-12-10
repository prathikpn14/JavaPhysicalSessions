package Typecasting;

public class Child extends Parent{
	//override m1()
	void m1() {
		System.out.println("child m1()");
	}
	
	//m2() and m3() - new child methods
	void m2() {
		System.out.println("child m2()");
	}
	
	void m3() {
		System.out.println("child m3()");
	}
}
