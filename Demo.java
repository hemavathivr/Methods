// Calling Non-Static Method from Static Block
//Create a class Test containing one static method and one non-static method.
//Call the static method inside a static block.
//Try calling the non-static method directly inside a static block.
//Observe the compilation error.
//Create an object and call the non-static method using that object inside the static block.

package com.StatAndNon;

public class Demo {
	static void add() {
		int a =10;
		int b=5;
		System.out.println(a+b);
	}
	 void sub(){
		 int a =10;
		 int b=5;
	   	System.out.println(a-b);
	 }
	 static {
		 add();
		 //sub();//cannot make a static reference to the non-static method sub() from the type Demo
	   Demo d=new Demo();
	   d.sub();
	 }
	 
	 
	public static void main(String[] args) {
		//Demo d1=new Demo();
		  // d1.sub();
	}

}
