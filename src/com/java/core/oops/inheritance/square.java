package com.practice.oops.inheritance;

public class square extends shape{
	
	int b = 35;
	
	int a = 25;
	
	public void rotate() {
		super.rotate();
		System.out.println("rotating square");
		
		System.out.println("rotating square child class " + a + " times");
	}
	
	public void printStaticVariable() {
		System.out.println("print b from square = " + b);
	}
	
	public void printprivateVariable() {
		System.out.println("print private c = " + getC());
	}
	

}
