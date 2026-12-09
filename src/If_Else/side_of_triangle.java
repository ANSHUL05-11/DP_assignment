package If_Else;
import java.util.Scanner;
public class side_of_triangle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st length: ");
        int s1 = sc.nextInt();
        System.out.print("Enter 2nd length: ");
        int s2 = sc.nextInt();
        System.out.print("Enter 3rd length: ");
        int s3 = sc.nextInt();

        if(s1+s2>s3 && s1+s3>s2 && s2+s3>s1){
            System.out.println("These can be sides of triangle");

        }
        else{
            System.out.println("These cannot be sides of triangle");
        }

    }
}


