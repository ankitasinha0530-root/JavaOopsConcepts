package com.practice.oops.inheritance;

public class InheritanceTest {

	public static void main(String[] args) {

		square sq = new square();
		sq.rotate();
		System.out.println();
		
		inheritance in = new square();
		in.rotate();
		System.out.println();
		
		inheritance in1 = new shape();
		in1.rotate();	
		System.out.println(); //Rotate !! 20 times
		
		shape sh = new shape();
		sh.printStaticVariable(); // static variable b is = 20
		System.out.println();
		
//		inheritance sh3 = new shape();
//		sh3.printStaticVariable(); // compile time error since printStaticVariable() is not present in inheritance
//		System.out.println();
		
		square sq1 = new square();
		sq1.printStaticVariable(); //ans = 35
		System.out.println();
		
		shape sq2 = new square();
		sq2.printStaticVariable(); //  ans = 35
		System.out.println();
		
		inheritance in3 = new inheritance();
		in3.rotate();	
		System.out.println(); //Rotate !! 20 times
		
		Amoeba am = new Amoeba();
		am.printA();
				
		
		shape sh1 = (shape) new inheritance(); // an error should occur here as inheritance is higher in hierarchy
		in1.rotate();	
		

		
		

	}

}
