//Create a class Product with a static method displayProduct(). Call this static method inside a non-static block and print product details.

package com.StatAndNon;

public class ProductDetails {
	static void displayProduct() {
		int p=3500;
		int q=4;
		int total=p*q;
		System.out.println(total);
	}
	{
		displayProduct();
		//int d=2;
		//int dis=total-d;
		
	}

	public static void main(String[] args) {
	ProductDetails p=new ProductDetails();

	}

}
