package string;

import java.util.Scanner;

public class Example_14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        StringBuffer b = new StringBuffer(a);
        b = b.reverse();
        String c = b.toString();

        if (a.equals(c)){
            System.out.println("Palindrome");

        }
        else{
            System.out.println("Not a palindrome");
        }


    }
}
