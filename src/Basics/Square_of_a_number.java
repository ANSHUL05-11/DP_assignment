package Basics;

import java.util.Scanner;

public class Square_of_a_number {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int square = n * n ;
        System.out.print("Square is: ");
        System.out.println(square);

    }
}
