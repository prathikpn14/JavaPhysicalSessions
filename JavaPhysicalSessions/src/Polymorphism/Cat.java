package Polymorphism;

public class Cat extends Animal{
	//sound()
	public void sound(String q) {
		System.out.println("Cat : "+q);
	}
	void callChildSoundMethod()
	{
		this.sound("MEOW");
		super.sound("ANIMAL SOUND");
		
	}
}
