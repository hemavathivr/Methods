//Create a method calculateBill(int price, int quantity) to calculate and print the total bill.

package com.MthodsNoReturnwithArgu;

public class TotalBill {
	static void calculateBill(int price, int quantity) {
		int tB=price*quantity;
		System.out.println(tB);
	}
	public static void main(String[] args) {
		calculateBill(5, 28);

	}

}
