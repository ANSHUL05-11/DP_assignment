package DP_assessment;

import java.util.Arrays;
import java.util.Scanner;

public class dp_q1 {
    static int Unique_ways(int n, int[] blocked) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            boolean isblocked = false;
            for (int x : blocked) {
                if (i == x) {
                    isblocked = true;
                    break;
                }
            }
            if (isblocked) {
                dp[i] = 0;
            } else if (i == 1) {
                dp[i] = dp[i - 1];
            } else {
                dp[i] = dp[i - 1] + dp[i - 2];
            }

        }
        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] blocked = new int[m];

        for (int i = 0; i < m; i++) {
            blocked[i] = sc.nextInt();
        }

        System.out.println(Unique_ways(n, blocked));
    }
}
