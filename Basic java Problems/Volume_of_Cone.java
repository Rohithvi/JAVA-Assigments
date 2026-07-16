//Formula: (π × r² × h) / 3

import java.util.Scanner;

public class Volume_of_Cone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        double volume = (3.14159 * radius * radius * height) / 3;

        System.out.println("Volume = " + volume);
    }
}
