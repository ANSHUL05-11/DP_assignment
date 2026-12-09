package arrays_practice;
import java.util.Scanner;
public class Problem_2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int even = 0;
        int odd = 0;

        for (int i = 0; i < n; i++ ){
            nums[i] = sc.nextInt();
            if (nums[i]%2 == 0) {
                even ++;
            }
            else {
                odd ++;
            }
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}

