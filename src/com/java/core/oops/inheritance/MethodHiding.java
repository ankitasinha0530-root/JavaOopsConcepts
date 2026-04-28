package com.practice.oops.inheritance;

class Parent5 {
    static void display() {
        System.out.println("Static method in Parent2");
    }
}

class Child5 extends Parent5 {
    static void display() {
        System.out.println("Static method in Child2");
    }
}

//class Child6 extends Parent5 {
//	
//    public void display() {								// Com;ile time error, since, display() method here is not static
//        System.out.println("Static method in Child2");
//    }
//}

public class MethodHiding {
    public static void main(String[] args) {
        Parent5 p = new Parent5();
        Parent5 c = new Child5();
        Child5 ch = new Child5();

        p.display();   // Static method in Parent
        c.display();   // Static method in Parent (compile-time type = Parent)
        ch.display();  // Static method in Child
    }
}
