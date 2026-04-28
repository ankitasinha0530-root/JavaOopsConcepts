package com.java.core.oops.statickeyword;

public class Statickjdhek {
//	In the above example, when B::sayHello executes, the hello field that will be accessed will be 
//	static field defined on type B and not inherited field of type A 
//	( since type B is closer in the type hierarchy to the perspective type B).

	public static void main(String[] args) {
		 Ch chObj = new Ch();
		 
		 chObj.sayHello(); // output --- 50
		 
	     System.out.println(Bh.hello);   // output --- 50 (constructor in Bh changed the value to 50)
	     
	     System.out.println("Ah instance hello via object: " + chObj.hello);   // static field from ch → 3 // 
	     System.out.println("Bh static hello via class: " + Bh.hello);         // static field from Bh → 120
	     System.out.println("Ch static hello via class: " + Ch.hello);         // static field from Ch → 3
	}

}

class Ah {
    public int hello; // INSTANCE FIELD, Has an instance field hello (non-static).
}

class Bh extends Ah {
	public static int hello = 120;  // STATIC FIELD (shadows Ah's instance field)

    public Bh() {
        this.hello = 50;  // assigns to INSTANCE hello from Ah, and update the static one as well
        				  //	Constructor can update the static variable
    }

    public void sayHello() {
        System.out.println(this.hello); // resolves to instance field
    }
}

//Declares a static field hello which hides (not overrides) the hello field in Ah.
//Has a constructor that sets this.hello = 50;.
//Important: this.hello here refers to the inherited instance field from Ah, because this always works with the instance, not class-level statics.
//sayHello() prints this.hello. Again → instance variable from Ah.
	
class Ch extends Bh {
    public static int hello = 3; // NEW STATIC FIELD, hides Bh.hello
}

//Declares another static field hello which hides Bh.hello.
//Does not override any methods.