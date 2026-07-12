//8. E-commerce – Discount Calculation
//Create a Java program to apply a discount.
//Take product price and discount percentage.
//Calculate the discount amount and final price.
//Display original price and discounted price.

package com.alex.basics;

public class DiscountCal {

	public static void main(String[] args) {
		
		double price = 500;
		double percent = 5;
		
		double discount_amount = ( price * percent ) / 100;
		double final_price = price - discount_amount;
		
		System.out.println("Original Price: " +price);
		System.out.println("Final Price: " +final_price);
		
	}
	
}
