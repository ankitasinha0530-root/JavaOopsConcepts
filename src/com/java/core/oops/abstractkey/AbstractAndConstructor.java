package com.java.core.oops.abstractkey;

abstract class Vehicle {
    Vehicle() {  // constructor
        System.out.println("Vehicle created");
    }
    abstract void drive();
}

class Car extends Vehicle {
    Car() {
        System.out.println("Car ready");
    }
    @Override
    void drive() {
        System.out.println("Driving a car");
    }
}

public class AbstractAndConstructor{
    public static void main(String[] args) {
        Vehicle v = new Car(); // constructor chaining happens
        v.drive();
    }
}

//Output

//Vehicle created
//Car ready
//Driving a car