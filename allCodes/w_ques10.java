package allCodes;

import java.util.Scanner;

public class w_ques10 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter the quantity: ");
        int q = s.nextInt();

        System.out.print("Enter the price per item: ");
        double p = s.nextDouble();

        double total = q * p;

        System.out.println("The total cost is: " + total);

        s.close();
    }
}