package week2Workshop;

class Vehicle_v{
	public void start() {
		System.out.println("I am a vehicle");
	}
}

class Car_c extends Vehicle_v{
	
	public void start() {
		super.start();
		System.out.println("I am a car");
	}
}

public class AccessParentClassMethod {

	public static void main(String[] args) {
		
		Car_c c = new Car_c();
		c.start();
	}

}
