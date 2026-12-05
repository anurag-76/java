package allCodes;

import java.util.Scanner;

public class w_ques7 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double p = s.nextDouble();

        System.out.print("Enter the rate of interest: ");
        double r = s.nextDouble();

        System.out.print("Enter the time period: ");
        double t = s.nextDouble();

        double si = (p * r * t) / 100;

        System.out.println("The simple interest is: " + si);

        s.close();
    }
}