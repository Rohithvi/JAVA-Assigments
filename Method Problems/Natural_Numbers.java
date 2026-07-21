//Write a function that returns the sum of first n natural numbers.
//formula of first n natural numbers = n*(n+1)/2

import java.util.Scanner;

public class Natural_Numbers {
    public static void sum(int n){
            int sum = n*(n+1)/2;
            System.out.println("sum of first natural " +n + " numbers "+sum);
    }
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the upto nth number ");
        int num = inp.nextInt();
        sum(num);
    }
}
