package arrays_practice;

import java.util.Scanner;

public class Problem_6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int[] arr = new int[n];
         int Positive = 0;
         int Negative = 0;
         int Zero = 0;
         for (int i=0 ; i<n ; i++){
             arr[i] = sc.nextInt();
             if (arr[i] > 0){
                 Positive += 1;
             }
             else if (arr[i] < 0){
                 Negative += 1;
             }
             else{
                 Zero +=1;
             }
         }

         System.out.println("Positive: " + Positive);
         System.out.println("Negative: " + Negative);
         System.out.println("Zero: " + Zero);

    }
}
