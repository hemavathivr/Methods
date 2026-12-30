//Create a method calculateInternetBill(int monthlyCharge, int extraUsageCharge) that returns the total bill.

package com.returntypeArguments;

public class CalculateInternetBill {
	static int calculateInternetBill(int monthlyCharge,int extraUsageCharge) {
		int totalBill=monthlyCharge+ extraUsageCharge;
		return totalBill;
		
	}
	public static void main(String[] args) {
		int totalBill=calculateInternetBill(500,150);
		System.out.println(totalBill);
	}

}
