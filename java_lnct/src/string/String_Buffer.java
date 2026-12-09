package string;

public class String_Buffer {
    static void main(String[] args) {

//        String a = "Hello";
//        StringBuffer b = new StringBuffer(a);
//        String c = b;
//        String d = b.toString();
        StringBuffer s1 = new StringBuffer();
        System.out.println(s1.capacity());
        s1.append("hello");

    }
}

// string buffer object cannot be converted to string
// by default capacity is 16
// new capacity =( old capacity * 2 ) + 2
// s1.trimtosize
// s1.ensurecapacity
