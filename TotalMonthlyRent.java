//Create a method calculateRent(int rentPerDay, int numberOfDays) that returns the total rent.
//Formula: rentPerDay * numberOfDays

package com.returntypeArguments;

public class TotalMonthlyRent {
	static int calculateRent(int rentPerDay,int numberOfDays) {
		int TotalRent=rentPerDay*numberOfDays;
	
		return TotalRent;
	}

	public static void main(String[] args) {
		int TotalRent=calculateRent(100,60);
		System.out.println(TotalRent);
		

	}

}
