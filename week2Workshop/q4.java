package week2Workshop;

interface Flyable{
	int user = 100; 		//by default public static final - so its value is constant but we
							//cannot keep changing variable
	public void fly(); 		//public abstract -- by default
}

class Bird implements Flyable{
	
	@Override 
	public void fly() {
		System.out.println("Bird is Flying");
	}
}

class Animal2 {
	public void eat() {
		System.out.println("Eating");
	}
}

class Eagle extends Animal2 implements Flyable{
	@Override
	public void fly() {
		System.out.println("Eagle is flying");
	}
}

public class q4 {

	public static void main(String[] args) {
		Eagle e1 = new Eagle();
		e1.eat();
		e1.fly();
	}

}
