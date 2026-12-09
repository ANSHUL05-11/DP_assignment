package arrays_practice;

import java.util.Scanner;

public class Problem_8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int[][] A = new int[R][C];
        for (int i = 0; i < R; i++){
            for (int j = 0; j < C; j++){
                A[i][j] = sc.nextInt();
            }
        }
        for (int j = 0; j < C; j++){
            for (int i = 0; i < R; i++){
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

    }
}
