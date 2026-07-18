import java.util.Scanner;

public class Reverse_Number {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        System.out.println("Enter Number");
        int num = input.nextInt();
      int  original = num;
        int n= 0;
       while (num>0) {
       int digits = num%10;
       n=n*10+digits;
       num/=10;
   }
   if(original == n){
    System.out.println("Palindrome");
   }
   else{
    System.out.println("Not a palindrome");
   }
    }
}
