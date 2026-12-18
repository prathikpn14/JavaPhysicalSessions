package ExceptionHandling;

public class NestedTry {
	public static void main(String[] args) {
		try {
			System.out.println(10/0);
			try {
				System.out.println(10/0);
			}
			catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("Inner catch block");
				System.out.println(e);
			}
		}
		catch(Exception e) {
			System.out.println("Outer catch block");
			System.out.println(e);
		}
	}
}
