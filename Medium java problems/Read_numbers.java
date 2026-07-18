//Read numbers until the user enters 0 and print:
// Sum of negative numbers
// Sum of positive even numbers
// Sum of positive odd numbers
import java.util.Scanner;

public class Read_numbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int negativeSum = 0;
         int positiveOddsum = 0;
          int positiveEvensum  = 0;
          System.out.println("Enter Numbers (0 to stop )");
        while (true){
            int num = input.nextInt();
            if (num== 0){
                break;
            } 
            if (num%2==0){
                positiveEvensum+=num;

            }
            else if (num<0){
                negativeSum+=num;

            }
            else{
                positiveOddsum+=num;
            }
        }
        System.out.println("Sum of Positive odd numbers " + positiveOddsum);
        System.out.println("Sum of  negative numbers " + negativeSum);
        System.out.println("Sum of Positive even numbers " + positiveEvensum);
    }
}
