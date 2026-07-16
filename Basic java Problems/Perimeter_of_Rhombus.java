import java.util.Scanner;
// perimeter of square and Rhombus is sme = * side
public class Perimeter_of_Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        double perimeter = 4 * side;

        System.out.println("Perimeter = " + perimeter);

}
}