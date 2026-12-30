//Create a method calculateTriangleArea(double base, double height) that returns the area.
//Formula: (base * height) / 2

package com.returntypeArguments;

public class AreaOfTriangle {
	static double calculateAreaOfTriangle(double base, double height) {
		double areaOfTri=base*height/2;
		return areaOfTri;
		
	}

	public static void main(String[] args) {
		double areaOfTri=calculateAreaOfTriangle(12,16);
		System.out.println(areaOfTri);

	}

}
