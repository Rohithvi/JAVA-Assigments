//Write a program to print the circumference and area of a circle 
// of radius entered by user by defining your own method.
import java.util.Scanner;

public class Circle {
    

    static void circle(double r) {
        double area = Math.PI * r * r;
        double circumference = 2 * Math.PI * r;

        System.out.println("Area = " + area);
        System.out.println("Circumference = " + circumference);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius ");
        double r = sc.nextDouble();

        circle(r);

        sc.close();
    }
}

