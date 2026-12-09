package If_Else;
import java.util.Scanner;

public class HW2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer : ");
        int n1 = sc.nextInt();

        if (n1<0){
            n1 = -n1;

        }

        if (n1<69){
            System.out.println("smaller than 69");

        }
        else {
            System.out.println("larger than 69");
        }
    }
}
