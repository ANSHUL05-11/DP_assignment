package arrays_practice;
import java.util.Scanner;
public class Problem_4 {
    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] enroll = new int[n];

        for (int i = 0; i<n ; i++) {
            enroll[i] = sc.nextInt();
        }
        int e1 = sc.nextInt();
        int index = -1;

        for (int i = 0; i<n ; i++){
            if (e1 == enroll[i]){
                index = i;
                break;
            }
        }
        System.out.println("index: "+index);


    }
}
