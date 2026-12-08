package Polymorphism;

public class MO {
	void m1() {
		System.out.println("m1 method");
	}
	void m1(int x) {
		System.out.println("m1 method with different no of parameters");
	}
	void m1(String x,int y) {   //declaration
		System.out.println("m1 method");		//body
	}
	void m1(int x,String y) {
		System.out.println("m1 method");
	}
	public static void main(String[] args) {
		MO obj = new MO();
		obj.m1(10,"Hii");
		obj.m1("Hii",10);
	}
}
