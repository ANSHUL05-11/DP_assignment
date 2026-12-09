package Loops;

import java.util.Scanner;

public class printing_factors {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i<=Math.sqrt(n); i++){
            if(n%i == 0 && i*i != n){
                System.out.print(i + " ");
                System.out.print(n/i + " ");
            } else if (i*i == n) {
                System.out.println(i);

            }

        }

    }
}
