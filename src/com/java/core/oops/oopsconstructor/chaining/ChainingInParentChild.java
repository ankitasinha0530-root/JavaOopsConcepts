package com.practice.oopsconstructor.chaining;

class Parent {
    Parent() {
        System.out.println("Parent no-arg constructor");
    }
    Parent(String msg) {
        System.out.println("Parent constructor: " + msg);
    }
}

class Child extends Parent {
    Child() {
        super("Hello from Child"); // 👈 calls Parent(String)
        System.out.println("Child no-arg constructor");
    }
}
public class ChainingInParentChild {
    public static void main(String[] args) {
        new Child();
    }
}

//Output
//
//Parent constructor: Hello from Child
//Child no-arg constructor