package If_Else;

import java.util.Scanner;

public class odd_even {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("enter any number: ");
        int n = sc.nextInt();
        if (n%2 == 0){
            System.out.println("even number");
        }
        else {
            System.out.println("odd number");
        }

    }
}
