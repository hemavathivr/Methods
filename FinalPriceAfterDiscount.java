//Create a method calculateFinalPrice(double price, double discount) that returns the final price.
//Formula: price - (price * discount / 100)

package com.returntypeArguments;

public class FinalPriceAfterDiscount {
	static double calculateFinalPrice(double price,double discount) {
		double finalPrice=price-(price*discount/100);
		return finalPrice;
	}

	public static void main(String[] args) {
		double finalPrice=calculateFinalPrice(250,10);
		System.out.println(finalPrice);
	}

}
