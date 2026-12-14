package LoopingStatements;

public class WhileLoop {
	public static void main(String[] args) {
		String s = "selenium";
		int i = 0;
		while(i<s.length())
		{
			System.out.println(s.charAt(i)+" ");
			i++;
		}
	}
}
