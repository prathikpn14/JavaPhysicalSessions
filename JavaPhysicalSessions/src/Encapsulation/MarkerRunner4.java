package Encapsulation;

public class MarkerRunner4 {
	public static void main(String[] args) {
		Marker4 obj = new Marker4("nataraj",100);
		Marker4 obj2 = new Marker4("apsara",120);
		String brand = obj.getBrand();
		int price = obj.getPrice();
		System.out.println(brand);	//nataraj
		System.out.println(price);	//100
		
		brand = obj2.getBrand();
		price = obj2.getPrice();
		System.out.println(brand);	//apsara
		System.out.println(price);	//120
	}
}
