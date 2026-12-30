//Create a method calculateArea(int length, int breadth) to calculate and print the area.

package com.MthodsNoReturnwithArgu;

public class AreaOfRectangle {
	static void calculateArea(int length, int breadth) {
		int area=length*breadth;
		System.out.println(area);
	}
	public static void main(String[] args) {
		calculateArea(12,14);
	}

}
