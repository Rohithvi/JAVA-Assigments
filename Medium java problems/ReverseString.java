import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your String : ");
        String word = input.nextLine();
        String ReverseString = "";

        for (int i = (word.length()-1);i >=0;i--){
                ReverseString +=word.charAt(i);
        }
        System.out.println("your Reverse Sting = " + ReverseString);

    }
}
