 //A person is eligible to vote if his/her age is greater than or equal to 18. 
 // Define a method to find out if he/she is eligible to vote.
 import java.util.Scanner;
public class Vote {
   

    static void checkVote(int age) {
        if (age >= 18)
            System.out.println("Eligible to Vote");
        else
            System.out.println("Not Eligible");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     System.out.println("Enter Your Age");
        int age = sc.nextInt();

        checkVote(age);

        sc.close();
    }
}

