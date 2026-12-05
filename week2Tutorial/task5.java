package week2Tutorial;

class Animal {
	String name;
	int age;
	float weight;
	String color;
}

class Dog extends Animal{
	String breed;
	boolean isIndoor;
}

class Cat extends Animal{
	int height;
}


public class task5 {

	public static void main(String[] args) {
		Dog d1 = new Dog();
		d1.name = "Tommy";
		d1.age = 8;
		d1.weight = 24;
		d1.color = "Balck & Tan";
		d1.breed= "German Shepherd";
		d1.isIndoor = true;
		
		System.out.println("Name: " +d1.name);
		System.out.println("Age: " +d1.age +"months");
		System.out.println("Wight: "+d1.weight);
		System.out.println("Color: " +d1.color);
		System.out.println("Breed: " +d1.breed);
		System.out.println("isIndoor: " +d1.isIndoor);
		
		Cat c1 = new Cat();
		c1.name = "Persian";
		c1.age = 13;
		c1.weight = 3.6f;
		c1.color = "orange";
		c1.height=24;
		System.out.println();
		System.out.println("Name: " +c1.name);
		System.out.println("Age: " +c1.age +"years");
		System.out.println("Wight: "+c1.weight);
		System.out.println("Color: " +c1.color);
		System.out.println("height: "+c1.height + "cm");
		

	}

}
