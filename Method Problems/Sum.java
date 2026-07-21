 //Write a program to print the sum of two numbers entered by user by defining your own method
 import java.util.Scanner;
public class Sum {
    
    static void sum(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number");
        int a = sc.nextInt();
        System.out.println("Enter Second Number");
        int b = sc.nextInt();

        sum(a, b);

        sc.close();
    }
}

