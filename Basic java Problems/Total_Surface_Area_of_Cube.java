//Formula: 6 × side²

import java.util.Scanner;

public class Total_Surface_Area_of_Cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        double area = 6 * side * side;

        System.out.println("Total Surface Area = " + area);
    }
}
