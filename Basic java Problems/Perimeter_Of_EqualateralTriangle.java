import java.util.Scanner;

public class Perimeter_Of_EqualateralTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Side: ");
        double side = sc.nextDouble();

        System.out.println("Perimeter = " + (3 * side));// perimeter of equalateral triangle = 3*side
    }
}
