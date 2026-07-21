//Define a method that returns the product of two numbers entered by user.

import java.util.Scanner;

public class Product {
       static int product(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number");
        int a = sc.nextInt();
        System.out.println("Enter Second Number");
        int b = sc.nextInt();

        System.out.println(product(a, b));

        sc.close();
    }
}
