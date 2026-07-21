//Write a function that returns all prime numbers between two given numbers.
import java.util.Scanner;


public class PrimeNum {
    static boolean Isprime(int a){
        if (a<2){
            return false;
        }
        for (int i=2;i<=Math.sqrt(a);i++){
            if(a%i==0)
                return false;
        }
        return true;

    }   
    static void prime(int start,int end){
        for (int i = start; i<=end;i++){
            if (Isprime(i)){
             System.out.println(i+ "");
            }
         
        }
    }
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter first number");
        int first = inp.nextInt();
        System.out.println("Enter last number");
        int last = inp.nextInt();
        prime(first, last);
        inp.close();
}
}