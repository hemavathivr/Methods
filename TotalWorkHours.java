
//Create a method calculateWorkingHours(int days, int hoursPerDay) that returns the total working hours.
//Formula: days * hoursPerDay

package com.returntypeArguments;

public class TotalWorkHours {
	static int calculateWorkingHours(int days,int hoursPerDay) {
		int totalWorkingHours=days*hoursPerDay;
		return totalWorkingHours;
	}
	public static void main(String[] args) {
		int totalWorkingHours=calculateWorkingHours(7,8);
		System.out.println(totalWorkingHours);
		
	}

}
