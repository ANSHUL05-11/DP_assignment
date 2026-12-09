package string;

public class Example_9 {
    static void main(String[] args) {
        String a = "This is a test string for testing";


        //System.out.println(a.indexOf("o"));
        //System.out.println(a.lastIndexOf("l"));
        System.out.println(a.indexOf("is"));
        System.out.println(a.indexOf("test"));
        System.out.println(a.indexOf("is", 3));
        System.out.println(a.lastIndexOf("test"));
    }
}
