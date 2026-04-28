package com.practice.oopsconstructor.chaining;

class Person {
    String name;
    int age;

    Person() {
        this("Unknown", 0); // 👈 chains to 2-arg constructor
    }

    Person(String name) {
        this(name, 18);     // 👈 chains to 2-arg constructor
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person initialized: " + name + ", " + age);
    }
}

public class ChainingInSameClass {
    public static void main(String[] args) {
        new Person();   /// Unknown, 0
        new Person("Alice"); //Alice, 18
        new Person("Bob", 25); //Bob, 25
    }
}