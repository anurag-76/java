package week2Workshop;

interface Swimable{
	public void swim();
}

interface Flyablee{
	public void fly();
}

class Duck implements Swimable , Flyablee{
	public void swim() {
		System.out.println("Duck is Swimming");
	}
	
	public void fly() {
		System.out.println("Duck is flying");
	}
}

public class Interface2 {

	public static void main(String[] args) {
		Duck d = new Duck();
		d.swim();
		d.fly();

	}

}
