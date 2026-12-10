package PolymorphismSession;

public class MethodOverloading1 {
	//achieves first rule = different no. of parameters/arguments
	public void m1() {
		System.out.println();
	}
	public void m1(int x) {
		System.out.println(x);
	}
	public void m1(int x,int y) {
		System.out.println(x+" "+y);
	}
	public static void main(String[] args) {
		MethodOverloading1 obj = new MethodOverloading1();
		obj.m1(); 		//first method m1()
		obj.m1(10); 	//second method m1(int)
		obj.m1(10,20);	//third method m1(int, int)
	}
}
