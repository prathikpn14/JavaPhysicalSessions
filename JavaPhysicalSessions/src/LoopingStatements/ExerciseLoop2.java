package LoopingStatements;

public class ExerciseLoop2 {
	public static void main(String[] args) {
		String s = "cloegraiocchzxeuax";
		int count = 0;
		int consonentCount = 0;
		for(int i = 0 ; i<s.length() ; i++)
		{
			char ch = s.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
			{
				count++;
			}
			else
			{
				consonentCount++;
			}
		}
		System.out.println(count);
		System.out.println(consonentCount);
	}
}
