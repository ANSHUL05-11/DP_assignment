package string;

import java.util.Scanner;

public class CQ_3 {
    static void main(String[] args) {


        int x = 3;
        int y = 3;
        String start = "2-2-E";
        String Path = "R M L M L M";
        String[] s = start.split("-");
        String[] p = Path.split(" ");
        String result = "";
        int a = Integer.parseInt(s[0]);
        int b = Integer.parseInt(s[1]);
        String c = s[2];
        if ( a < x && b < y ) {
            c = s[2];
            for (int i = 0; i < p.length; i++){
                if (p[i].equals("R")){
                    if(c.equals("N")) c = "E";
                    else if(c.equals("S")) c = "W";
                    else if(c.equals("E")) c = "S";
                    else if(c.equals("W")) c = "N";

                }
                else if (p[i].equals("L")) {
                    if (c.equals("N")) c = "W";
                    else if (c.equals("S")) c = "E";
                    else if (c.equals("E")) c = "N";
                    else if (c.equals("W")) c = "S";
                }
                else if (p[i].equals("M")) {
                    if (c.equals("N")) b += 1;
                    else if (c.equals("S")) b -= 1;
                    else if (c.equals("E")) a += 1;
                    else if (c.equals("W")) a -= 1;
                }
            }
        }
        if ( a <= x && b <= y ) {
            result = a + "-" + b + "-" + c;
            System.out.println(result);
        }
        else {
            System.out.println("error");
        }


    }
}
