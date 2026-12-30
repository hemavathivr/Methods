//Create a method calculateAnnualSalary(int monthlySalary) to calculate and print the annual salary.
//Formula: monthlySalary * 12

package com.MthodsNoReturnwithArgu;

public class EmployeeAnnualSalary {
	static void calculateAnnualSalary(int monthlySalary) {
		int annualSalary=monthlySalary*12;
		System.out.println(annualSalary);
	}
	public static void main(String[] args) {
		calculateAnnualSalary(20000);
	}

}
