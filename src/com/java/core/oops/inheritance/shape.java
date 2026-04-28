package com.practice.oops.inheritance;

public class shape extends inheritance{
	
	int a = 20;
	
	private int c = 15;
	
	public void rotate() {
		System.out.println("Rotate !! " + a + " times");
		
	}
	
	public void makeSound() {
		System.out.println("Shape is here !!");
		
	}
	
	public void printStaticVariable() {
		System.out.println(" static variable b is = " + b);
		
	}

	public int getC() {
		return c;
	}

	public void setC(int c) {
		this.c = c;
	}
	
	

}
