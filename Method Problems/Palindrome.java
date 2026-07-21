import java.util.Scanner;

public class Palindrome {

    static boolean palindrome(int a){
        int original = a;
        int temp = 0;
        while(a>0){
            int rem = a%10;
            temp = temp *10+rem;
            a/=10;
        }
       return original == temp; 
       

    }
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = inp.nextInt();
        if (palindrome(num)){
            System.out.println("Entered  number is a palindrome");
                }
                else {
                    System.out.println("Entered number is not a palindrome");
                }
                inp.close();
    }
    
}