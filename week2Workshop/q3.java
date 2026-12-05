package week2Workshop;

class Animal {
	public void sound() {
		System.out.println("I am an Animal");
	}
}

class Dog extends Animal{
	public void sound() {
		System.out.println("Bark");
	}
}

class Cat extends Animal{
	
	public void sound() {
		System.out.println("Meow");
	}
}
public class q3 {

	public static void main(String[] args) {
		
		
		Dog d = new Dog();
		d.sound();
		
		Cat c = new Cat();
		c.sound();
	}

}
