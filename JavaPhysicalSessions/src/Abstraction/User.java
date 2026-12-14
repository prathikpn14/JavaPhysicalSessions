package Abstraction;

public class User {
	public static void main(String[] args) {
		Mobile s = new Samsung("s24",75000,"black",true);
		Mobile r = new Redmi("note 10",25000,"green","user123");
//		s.camera();
//		r.camera();
		//access common features
		System.out.println(s.colour);
		System.out.println(s.price);
		System.out.println(s.name);
		
		System.out.println(r.colour);
		System.out.println(r.price);
		System.out.println(r.name);
		
		//accessing unique features of child class
		Samsung s1 = new Samsung("s23 ultra",50000,"white",false);
		s1.zoom100x();
		System.out.println(s1.facelock);
		Redmi r1 = new Redmi("note 12",35000,"blue","user456");
		r1.sdcard();
		System.out.println(r1.redmiAccountUsername);
	}
}
