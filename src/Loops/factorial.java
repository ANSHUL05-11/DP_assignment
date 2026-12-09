package Loops;

import java.util.Scanner;

public class factorial {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

//        int fact = 1;
//        while(n>=1){
//            fact *= n;
//            n--;
//        }
//        System.out.println((fact==0) ? 1 : fact);
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact*=i;
        }
        System.out.println(fact);
    }
}
