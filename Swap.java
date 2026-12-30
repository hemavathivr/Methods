//Create a method swap(int a, int b) to swap two numbers using a third variable and print the values before and after swapping.

package com.MthodsNoReturnwithArgu;

public class Swap {
	static void swap(int a ,int b) {
		System.out.println("Beforeswapping	a	"+ a);
		System.out.println("Beforeswapping	b	"+ b);
		int c=a;
		a=b;
		b=c;
		System.out.println("Afterswapping	a	"+ a);
		System.out.println("Afterswapping	b	"+ b);
	}
	public static void main(String[] args) {
		swap(15,20);

	}

}
