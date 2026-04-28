package com.practice.oops.inheritance;

class C10 {
	void f1() {
		System.out.println("f1 in class C1");
	}
}

class C20 extends C10 {
	void f1() {
		System.out.println("f1 in class C2");
	}
}

class C30 extends C20 {
	void f1() {
		System.out.println("f1 in class C3");
	}
}

public class InheTest {
	public static void main(String[] args) {
		C30 c30 = new C30();
		c30.f1();
	}
}