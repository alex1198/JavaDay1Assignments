//5. Insurance – Premium Calculation
//Write a Java program to calculate insurance premium.
//Take base premium amount as input.
//Add a fixed service charge to the premium.
//Display the final premium amount.

package com.alex.basics;

public class PremiumCalculation {

	public static void main(String[] args) {
		
		double base_amt = 10000;
		
		double fixrate = 100;
		
		double final_amt = base_amt + fixrate;
		
		System.out.println("The final premium amount is: " +final_amt);
		
	}
	
}
