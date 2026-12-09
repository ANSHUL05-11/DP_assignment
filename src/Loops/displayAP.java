package Loops;

import java.util.Scanner;

public class displayAP {
    //2,5,8,11
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        for(int i = 2; i<=3*n-1; i = i+3){
//            System.out.println(i+" ");
//        }

        // 4,10,16,22,...
        int a = 4, d = 6;
        for(int i =0; i<=n; i++){
            System.out.print(a+" ");
            a+=d;
        }
    }
}
