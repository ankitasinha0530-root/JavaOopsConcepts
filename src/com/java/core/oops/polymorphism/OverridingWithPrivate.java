package com.practice.oops.polymorphism;

class Parent1 {
    private void show() {
        System.out.println("Parent's private method");
    }
}

class Child1 extends Parent1 {
    void show() {
        System.out.println("Child's method");
    }
}

public class OverridingWithPrivate {
    public static void main(String[] args) {
        Parent1 obj = new Child1();
//        obj.show(); // What happens here? // compile time error
    }
}

//❌ Compilation Error — The method show() in Child does not override the method in Parent because private methods are not inherited.
//Instead, Child has a completely new method, but Parent obj = new Child(); refers to the Parent type, where show() does not exist.