import java.util.Scanner;

public class Perimeter_of_parallelogram {

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Base: ");
        double b = sc.nextDouble();

        System.out.print("Side: ");
        double s = sc.nextDouble();

        System.out.println("Perimeter = " + (2 * (b + s)));
    }
}