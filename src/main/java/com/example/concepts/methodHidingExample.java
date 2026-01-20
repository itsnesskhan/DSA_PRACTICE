package com.example.concepts;

class Aa {
    static void m1()  throws ArithmeticException {
        System.out.println("m1 in Aa");
    }

    void m2() {
        System.out.println("m2 in Aa");
    }
}
class Ba extends Aa {
//
//    void m1() throws Exception{// can't throw parent exception in child class if parent class method throws an exception
//        System.out.println("m1 in B");
//        System.out.println(10/0);
//    }

   static void  m1() throws ArithmeticException{
        System.out.println("m1 in B");
    }
}

public class methodHidingExample {
    public static void main(String[] args) {
        Aa b = new Ba();
        try{b.m1();}
        catch (ArithmeticException e){
            System.out.println("Arithmetic Exception caught in main");
        }



//        for( int i=0 ;i<5; System.out.println("m1 in B"),i++){}

    }


}
