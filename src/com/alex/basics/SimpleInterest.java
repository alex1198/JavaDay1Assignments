//9. Finance – Simple Interest
//Write a Java program to calculate simple interest.
//Take principal, rate of interest, and time as input.
//Calculate simple interest using formula.
//Display the interest amount.

package com.alex.basics;

public class SimpleInterest {

	public static void main(String[] args) {
		
		double principal = 15000;
		double rateOfInterest = 5;
		double time = 10;
		
		double simpleInterest = principal * (rateOfInterest/100) * time;
		
		System.out.println("The Simple Interest Amount is: " +simpleInterest);
		
	}
	
}
