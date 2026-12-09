package If_Else;
import java.util.Scanner;
public class real_number {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any real number: ");
        double n = sc.nextDouble();
        int x = (int)n;
        if(n-x == 0){
            System.out.println("Integer");
        }
        else {
            System.out.println("not Integer");
        }

    }
}
