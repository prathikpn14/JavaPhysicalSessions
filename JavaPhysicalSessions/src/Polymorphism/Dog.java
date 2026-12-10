package Polymorphism;

public class Dog extends Animal {
	//overriding sound();
	protected void sound(String s) {
		System.out.println("Dog : "+s);
	}
	void callSoundMethod()  //non static method
	{
		//child implementation
		this.sound("BOW");
		//parent implementation
		super.sound("ANIMAL SOUND");
		
	}
	public static void main(String[] args) { //static method
		Dog d = new Dog();
		d.callSoundMethod();
	}
}
