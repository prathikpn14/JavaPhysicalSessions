package PolymorphismSession;

public class MethodOverloading2 {
	//achieved by using 2nd rule = different datatypes
	public void m1(int x , int y)
	{
		System.out.println(x+" "+y);
	}
	public void m1(String x , int y){
		System.out.println( x +" "+ y);
	}
	public static void main(String[] args) {
		MethodOverloading2 obj = new MethodOverloading2();
		obj.m1(10, 20); 		//first overloaded method
		obj.m1("Hii", 30); 		//second overloaded method
	}
}
