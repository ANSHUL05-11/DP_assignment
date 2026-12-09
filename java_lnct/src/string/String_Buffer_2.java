package string;

public class String_Buffer_2 {
    static void main(String[] args) {
        StringBuffer s1 = new StringBuffer("Hello");
        // capacity becomes 16 + 5 = 21 if we add string during initialization.
        // length of string is added to old capacity
        System.out.println(s1.capacity());
        //System.out.println(s1.insert(1,"java"));
        //System.out.println(s1.insert(5,"java"));
        //System.out.println(s1.replace(1,3,"java"));
        System.out.println(s1.reverse());



    }

}
