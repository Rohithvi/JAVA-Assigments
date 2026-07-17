//Take integer inputs till the user enters 0 and print the largest number from all.
import java.util.Scanner;

public class Largest_Number {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter numbers ");
        int Largest_Number = 0;
        while(true){
            int n= input.nextInt();
            if (n>Largest_Number){
                Largest_Number=n;
            }
           
            if(n == 0){
                System.out.println("Largest number is "+Largest_Number);
                break;
            }
        }

    }
}
