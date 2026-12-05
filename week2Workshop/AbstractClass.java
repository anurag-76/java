package week2Workshop;

abstract class Shape{
	abstract void area();
	
}

class Circle extends Shape{
	
	double radius = 10.9;
	
	
	void area(){
		System.out.println("Area of Circle is : "+ (Math.PI *radius*radius));
	}
}

class Rect extends Shape{
	double length = 10.5;
	double width = 5.5;
	
	void area() {
		System.out.println("Area of reactangle is : "+ (length * width));
	}
}

public class AbstractClass {

	public static void main(String[] args) {
		Circle c = new Circle();
		c.area();
		Rect r = new Rect();
		r.area();

	}

}
