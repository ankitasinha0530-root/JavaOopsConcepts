package com.practice.oops.inheritance;

public class covariant{
	
}

class Animal {
	
}

class Dog extends Animal { 
	
}

class Parent8 {
    Animal getPet() {
        return new Animal();
    }
}

class Child8 extends Parent8 {
    @Override
    Dog getPet() {   // 👈 Covariant return type
        return new Dog();
    }
}
