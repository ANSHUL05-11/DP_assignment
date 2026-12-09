package Basics;

import java.util.Scanner;

public class Area_of_circle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // for taking inputs
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        double a = 3.141592*r*r;
        System.out.print("Area is: ");
        System.out.println(a);

    }
}
