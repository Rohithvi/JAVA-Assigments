//First 100 units → ₹1.5/unit
//Next 100 units → ₹2.5/unit
//Above 200 → ₹4/unit
//caluclate Electricity Bill

import java.util.Scanner;

public class Electricity_Bill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your units");
        int units = input.nextInt();
        double bill = 0;
        if (units<=100){
            bill = units* 1.5;
        }
        else if (units<=200){
            bill = (100*1.5)+((units-100)*2.5);
        }
        else {
          bill =(100*1.5)+100*2.5+(units-200)*4;
        }
        System.out.println("your electricity bill is $"+ bill);
    }
}
