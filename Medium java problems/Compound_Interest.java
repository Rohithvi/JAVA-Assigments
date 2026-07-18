//Formula:
//A = P(1 + R/100)^T
//CI = A - P

import java.util.Scanner;

public class Compound_Interest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the Principle ");
        double P = input.nextDouble();

        System.out.println("Enter the Rate ");
        double R = input.nextDouble();

         System.out.println("Enter the Time ");
        double  T = input.nextDouble();

        double A = P *Math.pow((1+R/100),T);

        double CI = A - P;

        System.out.println("compount Intrest is "+ CI);

        System.out.println("Total Amount $" + A);
    }
}
