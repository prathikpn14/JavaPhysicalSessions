package PolymorphismSession;

public class MethodOverloading3 {
	//achieving 3rd rule = different position/order of datatype
	public void m1(int x,int y ,String z)
	{
		System.out.println(x+" "+y+" "+z);
	}
	public void m1(String x,int y,String z)
	{
		System.out.println(x+" "+y+" "+z);
	}
	public static void main(String[] args) {
		MethodOverloading3 obj = new MethodOverloading3();
		obj.m1(10, 20, "Hello");		//calls first method
		obj.m1("Hello", 10, "Bye");		//calls second method
	}
}
