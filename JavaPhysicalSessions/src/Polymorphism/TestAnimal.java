package Polymorphism;

public class TestAnimal {
	public static void main(String[] args) {
		//child implementations
		Animal d = new Dog();
		Animal c = new Cat();
		d.sound("Bow");		//Dog class overridden method
		c.sound("Meow");	//Cat class overridden method
		
		//Parent Implementations
		Animal a = new Animal();
		a.sound("Animal sound");	//Animal class
	}
	
	void callSoundMethod()
	{
		//this.sound(); //not allowed
		//super.sound(); //not allowed
	}
}
