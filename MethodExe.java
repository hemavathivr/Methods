// static and non sttaic execution
//Create a class Demo containing:
//One static method staticMethod().
//One non-static method nonStaticMethod().
//One static block.
//One non-static block.
//Call the appropriate methods from both blocks and observe the execution order.

package com.StatAndNon;

public class MethodExe {
	static void demoMethod() {
		System.out.println("m1");
		
	}
	void displayMethod(){
		System.out.println("m2");

	}
		static{
		demoMethod();
	}
		{
			//MethodExe d=new MethodExe();
			displayMethod();
		}

	public static void main(String[] args) {
		//MethodExe d=new MethodExe();

	}

}
