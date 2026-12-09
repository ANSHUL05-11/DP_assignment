package string;

public class Example5 {
    static void main(String[] args) {
        String a = "Hello";
        String b = a.toLowerCase();
        System.out.println(b);
        for (int i = 0; i < b.length(); i++) {
            System.out.println((int) b.charAt(i) - 96);
        }
    }
}
