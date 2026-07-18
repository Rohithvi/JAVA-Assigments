//Find nCr & nPr

//Formula:

//nPr = n! / (n-r)!
//nCr = n! / (r! * (n-r)!)
import java.util.Scanner;

public class Permutations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.println("Enter r");
         int r = input.nextInt();
       System.out.println("Enter n");
       int n = input.nextInt();
            long nFact = 1;
            long rFact = 1;
            long nrFact = 1;
       for (int i = 1; i< n;i++){
        nFact *=n;
       }
       for (int i = 1; i< r;i++){
        rFact *=r;
       }
       for (int i = 1; i< (n-r);i++){
        nrFact *=(n-r);
       }
       long npr = nFact/nrFact;
       long ncr = nFact/(rFact*nrFact);

       System.out.println("nPr = " + npr);
       System.out.println("nCr= "+ ncr);

    }
    
}
