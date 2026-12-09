package If_Else;
// take positive integer input and tell if it is divisible by 5 or not
import java.util.Scanner;

public class HW1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any positive integer: ");
        int n = sc.nextInt();
        if (n%5 == 0) {
            System.out.println("The number is divisible by 5");
        }
        else {
            System.out.println("The number is not divisible by 5");
        }
    }
}
