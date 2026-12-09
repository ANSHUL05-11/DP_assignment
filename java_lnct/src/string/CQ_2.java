package string;

import java.util.Scanner;

public class CQ_2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String firstName = sc.next();
        String secondName = sc.next();
        int pin = sc.nextInt();
        String s = String.valueOf(pin);
        int n = sc.nextInt();
        String large = "";
        String small = "";

        String Username = "";

        if(firstName.length() == secondName.length()){
            if(firstName.compareTo(secondName) > 0 ){
                large = firstName;
                small = secondName;
            }
            else{
                large = secondName;
                small = firstName;

            }
        }

        else {
            if (firstName.length() > secondName.length()) {
                large = firstName;
                small = secondName;


            } else if (firstName.length() < secondName.length()) {
                large = secondName;
                small = firstName;

            }


        }
        large = large.toUpperCase();
        small = small.toLowerCase();
        Username += small.charAt(0);
        Username += large;
        Username += s.charAt(n - 1);
        Username += s.charAt(s.length() - n);

        System.out.println( Username );



    }
}
