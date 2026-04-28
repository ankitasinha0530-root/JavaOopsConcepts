package com.practice.oops.inheritance;

class Parent18 {
    void show() {
        System.out.println("In Parent, this is: " + this.getClass().getName());
    }
}
class Child18 extends Parent18 { }

public class ThisAndInheritance {
    public static void main(String[] args) {
        Parent18 obj = new Child18();
        obj.show();  
        
        Child20 c20 = new Child20();
        c20.display();
        
        new Child30();
    }
}

class Parent20 {
    int x = 10;
}
class Child20 extends Parent20 {
    int x = 20;
    void display() {
        System.out.println(this.x);  // 20 (child’s x, since this refers to Child object)
        System.out.println(super.x);
    }
}

class Parent30 {
    Parent30() {
        System.out.println("Parent constructor, this is: " + this.getClass().getName());
        System.out.println("Parent constructor, this is: " + super.getClass().getName());
    }
}
class Child30 extends Parent30 {
    Child30() {
    	System.out.println();
        System.out.println("Child constructor, this is: " + this.getClass().getName());
        
        System.out.println("Child constructor, this is: " + super.getClass().getName());
    }
}