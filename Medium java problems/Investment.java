//Formula: Future Value = Present Value × (1 + rate/100)^years

import java.util.Scanner;

public class Investment {
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

        System.out.print("Present Value: ");
        double principal = sc.nextDouble();

        System.out.print("Interest Rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Years: ");
        int years = sc.nextInt();

        double futureValue = principal * Math.pow((1 + rate / 100), years);

        System.out.println("Future Investment Value = $" + futureValue);
    }
}
    

