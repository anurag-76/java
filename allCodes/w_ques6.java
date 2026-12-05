package allCodes;
import java.util.Scanner;

public class w_ques6 {

	public static void main(String[] args) {
		 
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the temperature in Celsius: ");
		double c = s.nextDouble();
		double f = c*(9.0/5.0)+32;
		System.out.println("The temperature in fahrenheit is: "+f);
		
		s.close();
	}

}
