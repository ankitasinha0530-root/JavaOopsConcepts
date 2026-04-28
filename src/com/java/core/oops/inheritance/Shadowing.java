package com.practice.oops.inheritance;

class Parent1 {
    { System.out.println("Parent IIB"); }
    Parent1() { System.out.println("Parent Constructor"); }
}

class Child1 extends Parent {
    { System.out.println("Child IIB"); }
    Child1() { System.out.println("Child Constructor"); }
}

public class Shadowing {
    public static void main(String[] args) {
        new Child1();
    }
//    Parent IIB
//    Parent Constructor
//    Child IIB
//    Child Constructor
}
