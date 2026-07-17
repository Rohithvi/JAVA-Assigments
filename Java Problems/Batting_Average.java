import java.util.Scanner;

public class Batting_Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total runs: ");
        int runs = sc.nextInt();

        System.out.print("Enter times out: ");
        int out = sc.nextInt();

        if (out == 0) {
            System.out.println("Batting Average cannot be calculated.");
        } else {
            double average = (double) runs / out;
            System.out.println("Batting Average = " + average);
    }
}
}