package string;

import java.util.Scanner;

public class S2_P1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();

        a = a.toUpperCase();
        b = b.toUpperCase();

        String[] c = b.split(":");
        int pos = 0;
        String d = "";


        for(int i = 0; i < a.length(); i++ ){
            if (a.charAt(i) == '_'){
                pos = i;
                d = a.substring(pos,a.length());


            }
        }


    }
}
