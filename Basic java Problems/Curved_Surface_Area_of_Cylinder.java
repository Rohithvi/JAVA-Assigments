//Formula: 2 × π × r × h

import java.util.Scanner;

public class Curved_Surface_Area_of_Cylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        double area = 2 * 3.14159 * radius * height;

        System.out.println("Curved Surface Area = " + area);
    }

}
