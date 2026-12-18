package ExceptionHandling;

public class ReturnStatement {
	public static void main(String[] args) {
		
		System.out.println(m1());
	}
	
	static int m1() {
		try {
			System.out.println(10/0);
			return 100;
		}
		catch(Exception e) {
			return 200;
		}
		finally {
			return 300;
		}
	}
}
