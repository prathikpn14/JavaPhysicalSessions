package General;

public class ConditionalStatements {
	public static void main(String[] args) {
		/*
		 * CONDITIONAL STATEMENTS
		 * if 
		 * if else
		 * if else if
		 * nested if
		 * switch
		 */
		
		//if block
		System.out.println("============IF===============");
		String s = "Hii";
		if(s.equals("Hii")) {
			System.out.println("if block executed");
		}
		//if - else
		System.out.println("============IF ELSE==============");
		int a = 10;
		if(a>20) {
			System.out.println("true condition");
		}
		else {
			System.out.println("false condition");
		}

		//combination of nested if and if else if statements
		int marks = 60;
		if(marks<100 && marks>0){
			if(marks>90)
			{
				System.out.println("Distinction");
			}
			else if(marks > 70)
			{
				System.out.println("First Class");
			}
			else if(marks > 35)
			{
				System.out.println("Second Class");
			}
			else if(marks < 35)
			{
				System.out.println("Fail");
			}
			else 
			{
				System.out.println("Invalid Input");
			}
		}
	}
}
