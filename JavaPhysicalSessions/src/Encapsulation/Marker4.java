package Encapsulation;

public class Marker4 {
	//states
	private String brand;
	private int price;
	
	//constructor
	public Marker4(String brand,int price) {
		this.brand = brand;
		this.price = price;
	}
	
	//behavior
	public void details() {
		System.out.println("Brand : " + brand);
		System.out.println("Price : " + price);
	}
	
	//getters
	public String getBrand() {
		//System.out.println(brand);
		return brand;
	}
	
	public int getPrice() {
		//System.out.println(price);
		return price;
	}
	
}
