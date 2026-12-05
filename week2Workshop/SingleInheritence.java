package week2Workshop;

class Vehicle{
	public void start() {
		System.out.println("Starting Vehicle");
	}
}


class Car extends Vehicle {
	
	@Override
	public void start() {
		System.out.println("Car started");
	}
}
public class SingleInheritence {

	public static void main(String[] args) {
		Car c = new Car();
		
		c.start();

	}

}
