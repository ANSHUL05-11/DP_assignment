package Loops;

import java.util.Scanner;

// find if a no. is prime
public class break_continue {
    static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        boolean flag = true; // true means prime
        for(int i=2; i<=Math.sqrt(n); i++){
            if (n%i==0){
                flag = false;
                break;
            }
        }
        if (n==1) System.out.println("neither prime nor composite");
        else if(flag==false) System.out.println("Composite number");
        else if(flag==true) System.out.println("Prime number");

    }
}
