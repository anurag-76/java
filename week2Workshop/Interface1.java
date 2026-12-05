package week2Workshop;

interface Runnable{
	void run() ;
}

class Car_v implements Runnable{
	@Override
	public void run() {
		System.out.println("Car is running");
	}
}

public class Interface1 {

	public static void main(String[] args) {
		Car_v car = new Car_v();
		car.run();

	}

}
