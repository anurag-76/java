package week2Workshop;

abstract class Appliance{
	
	abstract void operate();
	
	void turnOn() {
		System.out.println("The maching is turned on");
	}
}

class WashingMachine extends Appliance{
	void operate() {
		System.out.println("Clothes are being washed");
	}
}

public class AbsWithConreteMethod {

	public static void main(String[] args) {
		WashingMachine w = new WashingMachine();
		w.turnOn();
		w.operate();

	}

}
