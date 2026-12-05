package allCodes;
import java.util.Scanner;

public class w_ques5 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter length of a side: ");
		double a = scan.nextDouble();
		
		double area = Math.pow(a,2);

		System.out.println("Area of Square is: "+ area);
		
		scan.close();
	}

}

