package Polymorphism;

public class MethodOverloadingClass {
	
	int m1(int x,String u) {		//non static
		return x;
	}
	
	private static void m1() {		//static 
		System.out.println("static method m1");
	}
	
	final protected static String m1(String s,int q)	//static
	{
		return s;
	}
	
	public void m1(double d) {		//non static
		System.out.println(d);
	}
	
	public MethodOverloadingClass m1(MethodOverloadingClass p) {
		return new MethodOverloadingClass();
	}
	
	public static void main(String[] args) {		//static
		MethodOverloadingClass mo = new MethodOverloadingClass();
		int x = mo.m1(10,"Hii");		//1st method
		System.out.println(x);
		m1();					//2nd method
		String s = m1("Hello",56);	//3rd method
		System.out.println(s);
		mo.m1(10.33); 			//4th method
		MethodOverloadingClass mo2 = mo.m1(mo);
		
	}
}
