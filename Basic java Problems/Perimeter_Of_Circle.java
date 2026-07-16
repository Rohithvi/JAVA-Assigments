  import java.util.Scanner;
public class Perimeter_Of_Circle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Radius: ");
        double r = sc.nextDouble();

        double perimeter = 2 * 3.14159 * r; //perimeter of circle 2*pi*r

        System.out.println("Perimeter = " + perimeter);
    }
}

