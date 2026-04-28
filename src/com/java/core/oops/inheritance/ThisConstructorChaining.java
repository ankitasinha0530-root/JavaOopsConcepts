package com.practice.oops.inheritance;

class Student {
    String name;
    int age;

    Student() {
        this("Unknown", 0); // calls 2-arg constructor
    }

    Student(String name) {
        this(name, 18); // calls 2-arg constructor
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " - " + age);
    }
}

public class ThisConstructorChaining {
    public static void main(String[] args) {
        new Student().display();          // Unknown - 0
        new Student("Alice").display();   // Alice - 18
        new Student("Bob", 25).display(); // Bob - 25
    }
}

// Example - 2

class Account {
    int accNo;
    double balance;

    Account(int accNo) {
        this(accNo, 0.0); // chain to full constructor
    }

    Account(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
}