//Subtract the Product and Sum of Digits of an Integer

import java.util.Scanner;

public class SumDigits{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number");
        int n = input.nextInt();
        int product = 1;
        int sum = 0;

        while(n>0){
            int digits = n%10;
             product *= digits;
             sum +=digits;
             n/=10;
        }
        System.out.println(sum);
        System.out.println(product);

        System.out.println("Answer =" +(product- sum));
    }

}