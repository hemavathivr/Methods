//Create a method calculateTotal(int m1, int m2, int m3, int m4, int m5) to calculate and print the total marks.

package com.MthodsNoReturnwithArgu;

public class TotalMarks {
	static void calculateTotal(int m1,int m2,int m3,int m4,int m5) {
		int totalMarks=m1+m2+m3+m4+m5;
		System.out.println(totalMarks);
	}

	public static void main(String[] args) {
		calculateTotal(56,86,96,87,78);

	}

}
