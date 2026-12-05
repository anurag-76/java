package Week3Tutorial3;

class AreaCalculator {

	public void calculateArea() {
		System.out.println("Calculating Area");
	}
}

class rectangle extends AreaCalculator{
	
	public void calculateArea(int length , int breadth) {
		int rect = length * breadth;
		System.out.println("Area of Rectangle : "+ rect);
	}
}

class square extends AreaCalculator{
	
	public void calculateArea(int length) {
		int sq = length * length;
		System.out.println("Area of Square : "+ sq);
	}
}

class triangle extends AreaCalculator{
	
	public void calculateArea(double breadth , double height) {
		double tri = (height * breadth)*0.5;
		System.out.println("Area of Triangle : "+ tri);
	}
}


public class task2 {

	public static void main(String[] args) {
		rectangle r = new rectangle();
        square s = new square();
        triangle t = new triangle();

        r.calculateArea(12, 15);
        s.calculateArea(5);
        t.calculateArea(10, 8);
		
		

	}

}
