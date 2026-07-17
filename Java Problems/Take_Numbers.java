//Take integer inputs till the user enters 0 and print the sum of all numbers
import java.util.Scanner;

public class Take_Numbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter numbers");
        while (true){
            int n= input.nextInt();
            sum +=n;
            if (n == 0){
                System.out.println("sum is "+ sum);
                break;
            }


        }
    }
}
