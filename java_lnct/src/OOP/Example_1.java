package OOP;

public class Example_1 {

    int a = 100; // instance variable (depends on its object)
    static int b = 200; // static variable (depends on entire program)

    static void main(String[] args) {
        int c = 100; // local variable (dependent on its method, constructor and block)


    }
}
// LV gets memory in stack
// IV gets memory in heap
// SV gets memory in non heap area (i.e. class)
// object ka kaam khatam to instance variable ki memory bhi chin li jati hai
// SV ka memory deallocation program khatam hone par
// LV ka deallocation method ke khatam hone par ho jata hai