package PolymorphismSession;

public class Runner1 {
	public static void main(String[] args) {
		A1 obj = new A1();		//A
		obj.m1();
		B1 obj2 = new B1();		//B
		obj2.m1();
		A1 obj3 = new B1();		//B
		obj3.m1();
	}
}
