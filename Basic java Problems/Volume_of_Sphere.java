//Formula: (4/3) × π × r³

import java.util.Scanner;

public class Volume_of_Sphere {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double volume = (4.0 / 3) * 3.14159 * radius * radius * radius;

        System.out.println("Volume = " + volume);
    }
}
