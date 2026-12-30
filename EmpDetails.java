//Create a class Employee with a non-static method displayEmployee(). Call this method inside a non-static block and print employee details.

package com.StatAndNon;

public class EmpDetails {
	void displayEmployee() {
		String name="LOGA";
		int age=26;
		int empId=75;
		System.out.println(name);
		System.out.println(age);
		System.out.println(empId);
	}
    {
		 displayEmployee();
		// System.out.println(EmpDetails.name);
		//System.out.println(age);
		//System.out.println(empId);
		}
		 
	 
	public static void main(String[] args) {
		EmpDetails e=new EmpDetails();
		//e.displayEmployee();
	}

}
