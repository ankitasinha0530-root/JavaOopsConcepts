package com.practice.oopsconstructor.chaining;

class GrandParent {
    GrandParent() { System.out.println("GrandParent constructor"); }
}

class ParentG extends GrandParent {
    ParentG() { 
        super(); 
        System.out.println("Parent constructor"); 
    }
}

class ChildG extends ParentG {
    ChildG() {
        super();
        System.out.println("Child constructor"); 
    }
}

public class ChainingFullFlow {
    public static void main(String[] args) {
        new ChildG();
    }
}

//Output

//GrandParent constructor
//Parent constructor
//Child constructor