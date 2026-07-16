// Area Of Triangle = 1/2*Base*Height

import java.util.Scanner;

public class Area_Of_Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Base of a Triangle =");
        double base = input.nextDouble();
         System.out.print("Enter Height of a Triangle =");
        double height = input.nextDouble();
        double area= 0.5*base*height;
        System.out.println("Area of a Triangle =" + area);
        
    }
}
