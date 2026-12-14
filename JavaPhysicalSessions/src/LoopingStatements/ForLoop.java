package LoopingStatements;

public class ForLoop {
	public static void main(String[] args) {
		String s = "Selenium";
		//for(initialization ; condition ; re-initialization)
		for(int i = 0 ; i<s.length(); i++)
		{
			System.out.println(s.charAt(i) + " ");
		}
	}
}
