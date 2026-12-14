package Abstraction;

public abstract class Mobile {	//abstract class encapsulated class
	//states
	String name;
	int price;
	String colour;
	
	//constructor
	public Mobile(String name, int price , String colour) {
		this.name = name;
		this.price = price;
		this.colour = colour;
	}
	//behaviour
	abstract void camera();
	
	public void call() {
		System.out.println("Calling");
	}
}
