//Concept: Accept arguments, perform the operation and return the result using the return keyword.
//Create a method calculateDistance(int speed, int time) that returns the distance.
//Formula: speed * time

package com.returntypeArguments;

public class TotalDistance {
	static int calculateDistance(int speed,int time) {
		int distance=speed*time;
		return distance;
	}
	public static void main(String[] args) {
		int d=calculateDistance(16,28);
		int d1=calculateDistance(2,3);
		System.out.println(d);
	}

}
