import java.util.Scanner;

public class Pythagorean {
        static boolean pythagorean(int a, int b,  int c){
            int x= a*a;
            int y = b*b;
            int z = c*c;
       return (z==x+y)||(y==x+z)||(x==y+z);
        }
        public static void main(String[] args) {
            Scanner inp = new Scanner(System.in);
            System.out.println("Enter a first number");
            int a = inp.nextInt();
            System.out.println("Enter a Second number");
            int b = inp.nextInt();
            System.out.println("Enter a Third number");
            int c = inp.nextInt();
            if (pythagorean(a,b,c)){
                System.out.println("Entered numbers are pythagorean triplet");
            }
            else{
                System.out.println("Entered numbers not a pythagorean triplet");
            }
            inp.close();
        }
}
