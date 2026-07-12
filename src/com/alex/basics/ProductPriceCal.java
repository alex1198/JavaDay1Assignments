//7. E-commerce – Product Price Calculation
//Write a Java program for an online product.
//
//Take product name, price, and quantity.
//Calculate total cost = price × quantity.
//Display the final amount to pay.

package com.alex.basics;

public class ProductPriceCal {

	public static void main(String[] args) {
		
		String name = "Table";
		double price = 5000;
		int qty = 5;
		
		double total_cost = price * qty;
		
		System.out.println("The final amount to pay is: " +total_cost);
	}
	
}
