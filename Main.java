package com.codegnan.Excetions;

public class Main {

	/*public static void main(String[] args) {
		System.out.println("hai");
		System.out.println(" ravi");
		try {
		System.out.println(10/0);
		
		}catch(ArithmeticException e) {
		//}catch(NullPointerException e) { //IT SHOULD match exception name
		
		System.out.println("welcome to codegnan");
	}

  }*/

	public static void main(String[] args) {
		System.out.println("hai");
		System.out.println(" ravi");
		int[] num= {10,20};
		try {
			System.out.println(10/0);
			System.out.println(num[5]);
		
		}catch(ArithmeticException e) {
			System.out.println("hello");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("bye");
		}                          
		
		System.out.println("welcome to codegnan");
	}
}

// 1.we can write also through the or ||  for try with multi

//2.loop wholes are always statements should be in child to parent relation

