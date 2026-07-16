// Area of Isosceles Triangle = (Base *Height )/2
import java.util.Scanner;

public class Area_Of_Isosceles_Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base of triangle =");
        double base = input.nextDouble();
        System.out.print("Enter height of Triangle =");
        double height = input.nextDouble();
        double area = (base * height)/2;
        System.out.println("Area of Isosceles Triangle =" + area);
    }
}