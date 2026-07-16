// Area of Reactangle = Length * Breadth

import java.util.Scanner;

public class Area_of_Rectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Length of Rectangle =");
        double Length = input.nextDouble();
        System.out.print("Enter Breadth of a reactangle =");
        double Breadth = input.nextDouble();
        Double area = Length * Breadth;
        System.out.println("Area of a Rectanle ="+ area);
    }
}
