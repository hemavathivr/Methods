//Create a class Student with a static method displayCollege(). Call this method inside a static block and print the college name.

package com.StatAndNon;

public class StudentDetails {
	static void displayCollege() {
		String colName="SVPP";
		System.out.println(colName);
	}
		//static void m1(){
			//displayCollege();
			//m1();
		//}
	static{
		displayCollege();
	}
	public static void main(String[] args) {


}
}