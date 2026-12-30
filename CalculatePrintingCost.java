//Create a method calculatePrintingCost(int costPerPage, int numberOfPages) that returns the total printing cost.

package com.returntypeArguments;

public class CalculatePrintingCost {
	static int calculatePrintingCost(int costPerPage, int numberOfPages) {
		int totalPrintingCost=costPerPage*numberOfPages;
		return totalPrintingCost;
		
	}
	public static void main(String[] args) {
		int totalPrintingCost=calculatePrintingCost(2,45);
		System.out.println(totalPrintingCost);
		

	}

}
