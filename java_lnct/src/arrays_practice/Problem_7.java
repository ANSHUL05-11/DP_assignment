package arrays_practice;

import java.util.Scanner;

public class Problem_7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] A = new int[R][C];
        int[][] B = new int[R][C];
        int[][] Result = new int[R][C];

        for (int i = 0; i < R; i++ ){
            for (int j = 0; j < C; j++){
                A[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < R; i++ ){
            for (int j = 0; j < C; j++){
                B[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < R; i++ ){
            for (int j = 0; j < C; j++){
                Result[i][j] = A[i][j] + B[i][j];
            }
        }
        for (int i = 0; i < R; i++ ){
            for (int j = 0; j < C; j++){
                System.out.print(Result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
