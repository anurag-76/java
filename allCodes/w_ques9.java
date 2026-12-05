package allCodes;

import java.util.Scanner;

public class w_ques9 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double r = s.nextDouble();

        double area = Math.PI * r * r;

        System.out.println("The area of the circle is: " + area);

        s.close();
    }
}