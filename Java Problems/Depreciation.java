//Calculate Depreciation of Value
//Formula : Final Value = Original Value × (1 - Rate/100)^Years

import java.util.Scanner;

public class Depreciation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Original value :");
        double Original_value = input.nextDouble();

         System.out.print("Enter Rate :");
        double rate = input.nextDouble();

         System.out.print("Enter Years :");
        double Years = input.nextDouble();

        double Final_value = Original_value* Math.pow((1-rate/100),Years);

    }
}
