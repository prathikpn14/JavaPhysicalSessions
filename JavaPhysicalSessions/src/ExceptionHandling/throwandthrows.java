package ExceptionHandling;

public class throwandthrows {
	public static void main(String[] args) {
		try{
			m1(); //===> AE
		}
		finally {
			System.out.println("hii");
		}
		System.out.println("bye");
	}
	
	public static void m1() throws ArithmeticException{
		System.out.println(10/0); 	//throw new ArithmeticException();
	}
}
