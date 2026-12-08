package Encapsulation;

public class Marker3 {	//encapsulated class
	//states
	String brand;
	int price;
	
	//constructor
	public Marker3(String brand,int price) {
		this.brand = brand;
		this.price = price;
	}
	
	//Behavior
	public void write() {
		System.out.println("writing");
	}
}
