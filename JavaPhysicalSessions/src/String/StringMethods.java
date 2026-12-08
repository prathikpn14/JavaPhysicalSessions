package String;

public class StringMethods {
	public static void main(String[] args) {
		String s = "abcdef";
		
		//length() - returns the length of the String.
		int leng = s.length();
		System.out.println(leng);
		
		// charAt(int index) - returns char value
		// of that particular index.
		char c1 = s.charAt(3);
		System.out.println(c1);
		System.out.println(s.charAt(3));
		System.out.println(s.charAt(0));	//FIRST CHARACTER
		System.out.println(s.charAt(s.length()-1));	//LAST CHARACTER
		
		String s2 = "abc123";
		//equals(String) - return true when value is same.
		System.out.println(s2.equals("abc123"));
		
		//equalsIgnoreCase(String) - returns true when value is same
		// but it ignores the lowercase or uppercase.
		System.out.println(s2.equalsIgnoreCase("AbC123"));
		
		//concat(String) - return concatenated String
		String s3 = s.concat(s2);
		System.out.println(s3);
		
		//contains(String) - returns true if present.
		boolean b = s3.contains("123");
		System.out.println(b);
		
		//replace(oldChar,newChar) - return replaced String.
		s3 = s3.replace('b', 'o');
		System.out.println(s3);
		
		//replace(oldString,newString - return replaced String.
		s3 = s3.replace("cdef", "bbbb");
		System.out.println(s3);
		
		//substring(int startIndex) - returns part of the String
		System.out.println(s3.substring(2));
		
		//substring(int startIndex, int endIndex) - returns part of String
		// from start to end index
		System.out.println(s3.substring(3,6));

		
		//toCharArray() - returns a array of characters.
		char[] charArray = s3.toCharArray();
		for(int i = 0 ; i < charArray.length ; i++)
		{
			System.out.print(charArray[i]+" ");
		}
		System.out.println();
		
	}
}
