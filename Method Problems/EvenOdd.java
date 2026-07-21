//Define a program to find out whether a given number is even or odd.
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter a Number");
        int Num = inp.nextInt();
        OddEven(Num);
        inp.close();
    }
    static void OddEven(int a){
        if (a%2 == 0){
        System.out.println("Entered number is an Even Number");               
        }
        else {
            System.out.println("Entered number is an Odd");
        }
    }
}
