package com.example.concepts;

class A {

	private void run() {

		System.out.println("Aa's Run method");
	}

}

class B extends A {

	public void run() throws NumberFormatException { // can make it public here but can't make it private as cannot reduce the
						// visibility of method here
		System.out.println("B's Run method");
	}
}

public class ChangeModifer {

	public static void main(String[] args) {
		A a =  new B();
//		a.run();
		int[] arr = {45,32,21,32,43,23,56,21,67,32,31,89,21,34,21};
//		Aa a = new B();  b's method will be called based on run tme object
//		a.run();

//		B b = new B();
//		b.run();


	}
}
