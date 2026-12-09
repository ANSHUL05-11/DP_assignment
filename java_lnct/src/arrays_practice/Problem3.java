package arrays_practice;
import java.util.Scanner;
public class Problem3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] price = new int[n];
        int max = 0;
        int min = 0;


        for (int i = 0 ; i < n ; i++ ){
            price[i] = sc.nextInt();
            if (price[i] > max){
                max = price[i];
            }
            else {

            }
            min = price[0];
            if (price[i] < min) {
                min = price[i];
            }

        }
        System.out.println("maximum : "+ max);
        System.out.println("minimum : "+ min);

    }
}
