//Create a method calculateInterest(int p, int t, int r) to calculate and print simple interest.
//Formula: (p * t * r) / 100

package com.MthodsNoReturnwithArgu;

public class SimpleIntrest {
	static void calculateIntrest(int p,int t, int r) {
		int Si=p*r*t/100;
		System.out.println(Si);
	}

	public static void main(String[] args) {
		calculateIntrest(3000,5,25);
	}

}
