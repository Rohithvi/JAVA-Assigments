//Define a method to find out if a number is prime or not.

import java.util.Scanner;

public class Prime {
    static boolean isPrime(int a){
        if (a<2){
            return false;
        }
        for (int i= 2;i <=Math.sqrt(a);i++){
            if (a%2 == 0)
                return false;
        }
        return true;
    } 
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);   
        System.out.println("Enter a Number");
        int n = inp.nextInt();
       if (isPrime(n)){
        System.out.println(n +" Is a Prime number ");
       }
       else{
        System.out.println(n +" Not a Prime Number");
       }
       inp.close();
        
    }
    
}
