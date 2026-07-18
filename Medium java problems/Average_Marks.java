import java.util.Scanner;

public class Average_Marks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in) ;
        System.out.print("Enter of Subjects ");
        int Subjects = input.nextInt();
        double n = 0;
        for (int i = 1;i<=Subjects;i++){
                System.out.print("Enter subject " +i+ " Marks = ");
            n +=input.nextDouble();
            
        }
        double Avg =(double)n/Subjects;
        System.out.println("Average Marks =" + Avg);
    }
}
