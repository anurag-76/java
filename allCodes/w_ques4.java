package allCodes;
import java.util.Scanner;

public class w_ques4 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter length of side a : ");
		double a = scan.nextDouble();
		System.out.print("Enter length of side b : ");
		double b = scan.nextDouble();
		System.out.print("Enter length of side c : ");
		double c = scan.nextDouble();
		
		double s = (a+b+c)/2;
		
		double area = Math.abs(s*(s-a)*(s-b)*(s-c));
		double area_of_triangle = Math.sqrt(area);
		
		System.out.println("Area of Triangle "+ area_of_triangle);
		
		scan.close();
	}

}
