//Rohith is allowed to go out with his friends only on the even days of August. 
// Count the number of days he can go out in the month of August.
public class Month {
public static void main(String[] args) {
    int month = 31;  //august has 31 days
    int count = 0;
    for (int i = 1;i<=month; i++){
        if (i%2 ==0)
            count++;

    }
    System.out.println("Rohith allolwed to go out for "+count + " days in August");
}
}
//August has 31 days.

// Even days are:

// 2, 4, 6, 8, 10, 12, 14,
// 16, 18, 20, 22, 24,
// 26, 28, 30
// Total = 15 days
