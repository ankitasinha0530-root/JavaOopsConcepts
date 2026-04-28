package com.practice.oops.inheritance;

class Parent40 {
    Parent40() {
        System.out.println("Parent constructor called");
        show();  // 👈 calls overridden method if child exists
    }

    void show() {
        System.out.println("Parent show()");
    }
}

class Child40 extends Parent40 {
    int x = 10;

    Child40() {
        super(); // 👈 always first line (implicit if not written)
        System.out.println("Child constructor called");
    }

    void show() {
        System.out.println("Child show(): x = " + x);
    }
}

public class ThisvsSuper {
    public static void main(String[] args) {
        new Child40();
    }
}

// Output

//1st Parent constructor called  --- When super() runs → Parent’s constructor executes.
//2nd Child show(): x = 0   --- Inside Parent’s constructor, it calls show().
//						--- But since show() is overridden, dynamic dispatch runs Child’s show().
//						---At this moment, Child’s instance variables (x = 10) haven’t been initialized yet → 
//						so x is still at its default value (0).
//3rd Child constructor called
