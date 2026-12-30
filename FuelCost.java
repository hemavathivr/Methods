//Create a method calculateFuelCost(double fuelPrice, double litres) that returns the total fuel cost.
//Formula: fuelPrice * litres

package com.returntypeArguments;

public class FuelCost {
	static double calculateFuelCost(double fuelPrice,double litres) {
		double totalFuelCost=fuelPrice*litres;
		return totalFuelCost;
	}

	public static void main(String[] args) {
		double totalFuelCost=calculateFuelCost(110,6);
		System.out.println(totalFuelCost);

	}

}
