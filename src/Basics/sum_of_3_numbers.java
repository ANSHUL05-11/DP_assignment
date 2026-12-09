package Basics;

import java.util.Scanner;

public class sum_of_3_numbers {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        double n1 = sc.nextDouble();
        System.out.print("Enter 2nd number: ");
        double n2 = sc.nextDouble();
        System.out.print("Enter 3rd number: ");
        double n3 = sc.nextDouble();

        System.out.print("Sum = ");
        System.out.println(n1 + n2 + n3);



    }
}
