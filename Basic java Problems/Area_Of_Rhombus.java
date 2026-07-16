import java.util.Scanner;

public class Area_Of_Rhombus {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Diagonal 1: ");
        double d1 = sc.nextDouble();

        System.out.print("Diagonal 2: ");
        double d2 = sc.nextDouble();

        double area = (d1 * d2) / 2;

        System.out.println("Area = " + area);
    }
}