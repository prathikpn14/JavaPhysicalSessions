package LoopingStatements;

public class ExerciseLoop1 {
	public static void main(String[] args) {
		String s = "CaAbcCDcefccCab";
		int count = 0;
		int nonCount = 0;
		for(int i = 0 ; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(ch=='C' || ch=='c')
			{
				count++;
			}
			else 
			{
				nonCount++;
			}
		}
		System.out.println("C count is : "+count);
		System.out.println("Non C count is : "+nonCount);
	}
}
