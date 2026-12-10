package Typecasting;

public class User {
	public static void main(String[] args) {
		 Parent c1 = new Child();
		 c1.m1();  
//		 c1.m2();
//		 c1.m3();
		 
		 Child c2 = new Child();
		 c2.m1();
		 c2.m2();
		 c2.m3();
	}
}
