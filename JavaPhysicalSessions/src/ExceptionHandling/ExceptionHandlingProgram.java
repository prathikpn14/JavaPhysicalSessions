package ExceptionHandling;

public class ExceptionHandlingProgram {
	public static void main(String[] args) {
		try {
			//risky code or abnormal statement
			//System.out.println(10/0);
			
			System.out.println("Hello");
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			//addressing the exception
			System.out.println(e);
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Finally block");
		}
		
		System.out.println("Hiii");
	}
}
