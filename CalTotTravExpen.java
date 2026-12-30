//Create a method calculateTravelExpenses(int busFare, int foodExpenses, int hotelCharges) to calculate and print the total travel expenses.
//Formula: busFare + foodExpenses + hotelCharges

//Use void, accept values through arguments and print the result inside the method.


package com.MthodsNoReturnwithArgu;

public class CalTotTravExpen {
	static void  calculateTravelExpenses(int busFare, int foodExpences, int hotelCharges) {
		int total=busFare+foodExpences+hotelCharges;
		System.out.println(total);
	}

	public static void main(String[] args) {
		calculateTravelExpenses(3000,2000,3000);
		
	}

}
