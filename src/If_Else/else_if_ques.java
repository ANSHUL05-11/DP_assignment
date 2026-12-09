package If_Else;
import java.util.Scanner;

public class else_if_ques {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer : ");
        int n = sc.nextInt();

        if (n%5 == 0 && n%3 == 0){
            System.out.println("Apurva");
        }
        else if (n%5 == 0){
            System.out.println("Riya");
        }
        else if (n%3==0){
            System.out.println("Banu");
        }
        else{
            System.out.println(("Isha"));
        }
    }
}
