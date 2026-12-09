package string;

public class Campus_Question {
    static void main(String[] args) {
        String a = "Fi_er";
        a = a.toUpperCase();
        String b = "Filter:FibRe:filer:fiber:fixer:fisher";
        b = b.toUpperCase();
        int pos = a.indexOf("_");
        String[] s = b.split(":");
        String output = "";

        for (int i = 0; i < s.length; i++ ){
            char ch = s[i].charAt(pos);
            String word = a.replace('_', ch);

            if (word.equals(s[i])){
                if(!output.isEmpty()){
                    output += ":";

                }
                output += s[i];

            }

        }
        if (output.isEmpty()) {
            System.out.println("ERROR-009");
        } else {
            System.out.println(output);
        }

    }
}
