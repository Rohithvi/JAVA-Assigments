import java.util.Scanner;
// Area of Circle = pi*r^2
// pi = 3.14159
public class Area_of_Circle{
 public static void main(String[] args) {
    Scanner radius = new Scanner(System.in);
    System.out.print("Enter radius =");
    Double r = radius.nextDouble();
    double Area= 3.14159*r*r;
    System.out.println("Area is Circle is "+Area);
}   
}