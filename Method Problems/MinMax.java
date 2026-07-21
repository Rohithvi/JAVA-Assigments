//Define two methods to print the maximum and the minimum number respectively
//  among three numbers entered by the user.


import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter First number");
        int num1 = inp.nextInt();
         System.out.println("Enter Second number");
        int num2 = inp.nextInt();
         System.out.println("Enter Third number");
        int num3 = inp.nextInt();
        int Largest = Largest(num1, num2, num3);
        int Smallest = Smallest(num1, num2, num3);
        System.out.println("Largest number is " + Largest);
        System.out.println("Smallest number is " + Smallest);
        inp.close();

    }
    static int Largest(int a, int b, int c){
        int max = a;
        if (b>max){
            max= b;
        }
        if (c>max){
            max = c;
        }
        return max;
    }
    static int Smallest(int a, int b, int c){
        int min = a;
        if (b<min){
            min= b;
        }
        if (c<min){
            min = c;
        }
        return min;
    }
}
