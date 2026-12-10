package PolymorphismSession;

public class Runner2 {
	public static void main(String[] args) {
		A2 obj = new B2();		//B
		obj.m1();
		A2 obj2 = new C2();		//C
		obj2.m1();
		B2 obj3 = new C2();		//C
		obj3.m1();
	}
}
