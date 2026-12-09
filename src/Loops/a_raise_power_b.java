package Loops;

import java.util.Scanner;

public class a_raise_power_b {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a;
        for(int i = 2; i<=b ; i++){
            c *= a;
        }
        System.out.println(a + " raised to the power "+b + " is " + c);
    }
}
