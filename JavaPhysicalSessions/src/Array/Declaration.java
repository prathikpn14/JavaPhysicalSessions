package Array;

public class Declaration {
	public static void main(String[] args) {
		//1st way
		int[] arr = { 10,20,30,40};
		System.out.println(arr[1]);
		
		//2nd way
		int[] ar1 = new int[5];		//empty array with default values
		System.out.println(ar1[0]);
		ar1[0] = 10;
		System.out.println(ar1[0]);
		
		//3rd way
		int[] ar2 = new int[] {100,200,300,400,500};
		System.out.println(ar2[3]);
	}
}
