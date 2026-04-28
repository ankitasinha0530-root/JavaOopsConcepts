package com.practice.oops.polymorphism;

class A1 {
	static {
		System.out.println("Static Block A");
	}

	{
		System.out.println("Instance Block A");
	}

	A1() {
		System.out.println("Constructor A");
	}
}

class B1 extends A1 {
	static {
		System.out.println("Static Block B");
	}

	{
		System.out.println("Instance Block B");
	}

	B1() {
		System.out.println("Constructor B");
	}
}

public class InstanceInitializationOrder {
	public static void main(String[] args) {
		B1 obj = new B1();
	}
}

// Output

//Static Block A
//Static Block B
//Instance Block A
//Constructor A
//Instance Block B
//Constructor B
