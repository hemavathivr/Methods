//Create a method calculateSquarePerimeter(int side) that returns the perimeter.
//Formula: 4 * side

package com.returntypeArguments;

public class PeriOfSquare {
	static int calculatePerimeterOfSquare(int side) {
		int perimeter=4*side;
		return perimeter;
	}

	public static void main(String[] args) {
		int perimeter=calculatePerimeterOfSquare(12);
		System.out.println(perimeter);
		

	}

}
