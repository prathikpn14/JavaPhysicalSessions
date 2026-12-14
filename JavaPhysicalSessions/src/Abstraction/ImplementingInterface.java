package Abstraction;

public class ImplementingInterface implements InterfaceAbstraction{
	//abstract method
	
	//override abstract method
	public void m1() {
		System.out.println("Hello");
	}
	
	public static void main(String[] args) {
		InterfaceAbstraction obj = new ImplementingInterface();
		obj.m1(); 			//getting functionality
	}
}
