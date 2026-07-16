//Formula: Base Area × Height

import java.util.Scanner;

public class Volume_of_Prism {
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base area: ");
        double baseArea = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        double volume = baseArea * height;

        System.out.println("Volume = " + volume);
    }    
}
}
