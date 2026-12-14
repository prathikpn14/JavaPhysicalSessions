package Abstraction;

public class Redmi extends Mobile{	//Implementation Class
	//unique feature of redmi
	String redmiAccountUsername;
	
	//constructor
	public Redmi(String name,int price,String colour,String redmiAccountName) {
		super(name,price,colour);
		this.redmiAccountUsername = redmiAccountName;
	}
	
	//overridden camera() method
	public void camera() {
		System.out.println("Redmis camera");
	}
	//unique feature of Redmi
	public void sdcard() {
		System.out.println("Redmi mobiles can have sdcard");
	}
}
