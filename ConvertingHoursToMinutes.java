//Create a method convertToMinutes(int hours) that returns the equivalent minutes.
//Formula: hours * 60

package com.returntypeArguments;

public class ConvertingHoursToMinutes {
	static int convertToMinutes(int hours) {
		int minutes=hours*60;
		return minutes;
	}

	public static void main(String[] args) {
		int minutes =convertToMinutes(46);
		System.out.println(minutes);

	}

}
