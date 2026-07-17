//Calculate Distance Between Two Points
//Formula: √((x₂ - x₁)² + (y₂ - y₁)²)

import java.util.Scanner;

public class Distance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("enter x1");
        double x1 = input.nextDouble();

        System.out.println("enter y1");
        double y1 = input.nextDouble();

        System.out.println("enter x2");
        double x2 = input.nextDouble();

        System.out.println("enter y2");
        double y2 = input.nextDouble();

        double distance = Math.sqrt(Math.pow(x2-x1,2) +Math.pow(y2-y1,2));
        
        System.out.println("Distance between two points " + distance);

    }
}
