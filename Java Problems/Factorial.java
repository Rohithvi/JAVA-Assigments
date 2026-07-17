import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long factorial =1;
        System.out.println("Enter a number ");
        long n= input.nextLong();
        for ( int i = 1; i<=n;i ++){
             factorial *=i;
        }
        System.out.println("Factorial of "+n+" = "+factorial);
    }
}