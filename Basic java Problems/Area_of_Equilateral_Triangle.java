import java.util.Scanner;

public class Area_of_Equilateral_Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter side of a triangle");
        double a = input.nextDouble();
        double area = (Math.sqrt(3)/4)*a*a;
        System.out.println("Area of triangle = "+ area);

    }

}
