package Basics;

import java.util.Scanner;

public class simple_interest {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principle amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter rate of interest: ");
        double r = sc.nextDouble();

        System.out.print("Enter time in years: ");
        double t = sc.nextDouble();

        System.out.print("SI = ");
        System.out.println((p*r*t)/100.0);

    }
}
