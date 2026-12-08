package String;

public class StringCompareToMethod {
	public static void main(String[] args) {
		//compareTo(String) = int is the return type.
		
		String s1 = "abc";
		String s2 = "abc";
		System.out.println(s1.compareTo(s2));  //0
		
		s2 = "acb";  //s1 = "abc"
		System.out.println(s1.compareTo(s2));

		s1 = "adc";
		s2 = "ab";
		System.out.println(s1.compareTo(s2));
		
		//length difference
		s1 = "java";
		s2 = "javac";
		System.out.println(s1.compareTo(s2));
		
		s2 = "javascript"; //s1 = "java"
		System.out.println(s1.compareTo(s2));
		
		s1 = "javascript Programming"; //s2 = "javascript"
		System.out.println(s1.compareTo(s2));

		
	}
}
