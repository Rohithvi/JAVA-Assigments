//Calculate Average of N Numbers
import java.util.Scanner;

public class Average {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter how many numbers  ");
        int n = input.nextInt();
        int sum = 0;
        for (int i = 1 ;i<=n;i++){
            System.out.println("Enter numbers ");
            sum+=input.nextInt();
           
        }
        double Average = sum/n;
        System.out.println("Average is "+ Average);

        }
}