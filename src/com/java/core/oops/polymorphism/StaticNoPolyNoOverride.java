package com.practice.oops.polymorphism;

class Parent {
    static void display() {
        System.out.println("Parent's static display()");
    }
}

class Child extends Parent {
    static void display() {
        System.out.println("Child's static display()");
    }
}

public class StaticNoPolyNoOverride {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();  // Calls Parent's static display(), NOT Child's
    }
}