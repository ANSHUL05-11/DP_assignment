package Loops;

import java.util.Scanner;

public class GPhw {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i<=n; i++){
            System.out.println(i);
            if (i>1) System.out.println((n-i+1));
            else System.out.println(n);

        }

    }
}
