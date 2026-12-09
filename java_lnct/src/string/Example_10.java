package string;

public class Example_10 {
    static void main(String[] args) {
        String a = "This is a test string for testing";

        System.out.println(a.substring(5));
        System.out.println(a.substring(5,11));// ending index is always excluded
    }
}
