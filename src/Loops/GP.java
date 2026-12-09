package Loops;


import java.util.Scanner;
// display GP 1,2,4,8... upto n terms
public class GP {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 1, r = 2;
        int n = sc.nextInt();
        for (int i=0; i<=n; i++){
            System.out.print(a+" ");
            a *= r;

        }

    }
}
