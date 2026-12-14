package Abstraction;

public class Samsung extends Mobile{	//implementation class
	//unique state of Samsung
	boolean facelock;
	
	//constructor
	public Samsung(String name, int price, String colour, boolean facelock) {
		super(name,price,colour);
		this.facelock = facelock;
	}
	
	//overridden method
	public void camera() {
		System.out.println("Samsung camera");
	}
	//unique feature of Samsung
	public void zoom100x() {
		System.out.println("Samsung mobile can zoom 100x");
	}
}
