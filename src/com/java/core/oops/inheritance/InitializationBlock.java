package com.practice.oops.inheritance;

class Parent {
    public int value = 10;
}

class Child extends Parent {
    public int value = 20;  // hides Parent.value
}

public class InitializationBlock {
    public static void main(String[] args) {
        Parent p = new Child();
        System.out.println(p.value);  // ?
        
        Child c = new Child();
        System.out.println(c.value);  // ?
    }
}
