package InterfacePackage;

public class Pcar implements Ac,Diesel,Sunroof{
	//implementAc();
	//implementDiesel();
	//implementSunroof();
	
	public void implementAc() {
		System.out.println("Pcar has Ac");
	}
	
	public void implementDiesel() {
		System.out.println("Pcar has Diesel Tank");
	}
	
	public void implementSunroof() {
		System.out.println("Pcar has Sunroof");
	}
}
