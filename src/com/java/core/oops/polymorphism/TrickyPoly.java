package com.practice.oops.polymorphism;

public class TrickyPoly {
    void method(int a, double b) {
        System.out.println("int, double");
    }

    void method(double a, int b) {
        System.out.println("double, int");
    }

    public static void main(String[] args) {
        TrickyPoly obj = new TrickyPoly();
//        obj.method(10, 10); // What happens here? // compiler issue
    }
}

//The compiler cannot determine which method to call because obj.method(10, 10) can match both methods via implicit type conversion.
//10 (int) can be promoted to double and vice versa.