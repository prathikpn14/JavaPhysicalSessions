package String;

public class StringSplitMethod {
	public static void main(String[] args) {
		//split() - returns a String array
		
		String s = "selenium";
		String[] str = s.split("");  //splits every character in the String
		for(int i = 0 ; i < str.length ; i++)
		{
			System.out.print(str[i] + " "); //s e l e n i u m 
		}
		System.out.println();
		str = s.split("e");
		for(int i = 0 ; i < str.length ; i++)
		{
			System.out.print(str[i]+" ");  //s l nium 
		}
		System.out.println();
		s = "abccbdc";
		str = s.split("c");
		
		for(int i = 0 ; i < str.length ; i++)
			System.out.println(str[i]+" ");		
		
		s = "This is java programming language.";
		str = s.split(" ");
		for(int i = 0 ; i < str.length ; i++)
			System.out.print(str[i]+" ");
		
	}
}
