package week2Tutorial;

class Shape{
	String color;
	
	Shape(String color){
		this.color = color;
	}
	
	void printArea() {
		System.out.println("Printing Area");
	}
}

class Rectangle extends Shape{
	float length;
	float width;
	
	Rectangle(String color, float length , float width){
		super(color);
		this.length = length;
		this.width = width;
	}
	
	@Override
	void printArea() {
		super.printArea();
		System.out.println("The area is : "+ length*width);
	}
}


public class task6 {

	public static void main(String[] args) {
		Rectangle r1 = new Rectangle("Red",12.5f,24.5f);
		r1.printArea();
		

	}

}
