package arrays_practice;

import java.util.Scanner;

public class Problem_9 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] score = new int[n];
        int sl = -1;
        for (int i = 0; i < n; i++) {
            score[i] = sc.nextInt();
        }
        int l = score[0];
        for (int i = 0; i < n; i++) {
            if (score[i] > l) {
                l = score[i];
            } else {

            }
        }
        for (int i = 0; i < n; i++) {
            if (score[i]>sl && score[i]<l){
                sl = score[i];
            }
            else {

            }
        }
        System.out.println("Second Largest: "+sl);
    }
}