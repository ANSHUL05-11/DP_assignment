package Basics;

public class Increment_decrement {
    static void main(String[] args) {
        int x = 10;
        int y = ++x; // y stores 11 since due to pre increment x's value gets incremented immediately
        System.out.println(x + " " + y);
//        int x = 10;
//        int y = x++; // y stores 10 and since due to post increment x's value gets incremented in next step
//        System.out.println(x + " " + y );

    }
}
