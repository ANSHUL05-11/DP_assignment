package If_Else;
import java.sql.SQLOutput;
import java.util.Scanner;

public class profit_loss {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the cost price: ");
        double cp = sc.nextDouble();
        System.out.print("Enter the selling price: ");
        double sp = sc.nextDouble();
        if (sp>cp){
            System.out.println("The seller made a profit of rs "+ (sp-cp));
            System.out.println("Profit percentage "+(((sp-cp)/cp)*100));
        }
        else if (sp == cp) {
            System.out.println("No profit or loss");
        }

        else {
            System.out.println("The seller incurred a loss of rs " + (cp-sp));
            System.out.println("Loss percentage "+(((cp-sp)/cp)*100));
        }
    }
}
