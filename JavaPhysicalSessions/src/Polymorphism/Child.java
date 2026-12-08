package Polymorphism;

public class Child extends Parent{
	//m1()  -  Parent
	
	void m1() {
		System.out.println("Child m1()");
	}
	
public static void main(String[] args){
		//calling overridden 
		Child c = new Child();
		c.m1();
		
		//calling parent method
		Parent p =new Parent();
		p.m1();
		
		c.callParentm1();
	}
	
	void callParentm1() {
		//calling parent method
		Parent p = new Parent();
		p.m1();
		super.m1();
		
		//calling overridden m1()
		this.m1();
		Child c = new Child();
	}
}
