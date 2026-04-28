package com.practice.oops.polymorphism;

class A {
    void display() {
        System.out.println("Display in A");
    }
}

class B extends A {
    void display() {
        System.out.println("Display in B");
    }
}

class C extends B {
    void display() {
        System.out.println("Display in C");
    }
}

public class OverridingWithUpcasting {
    public static void main(String[] args) {
        A obj1 = new B();
        A obj2 = new C();
        obj1.display(); // Display in B
        obj2.display(); // Display in C
    }
}
