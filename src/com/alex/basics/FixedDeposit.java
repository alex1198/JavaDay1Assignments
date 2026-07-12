//14. Banking – Interest on Fixed Deposit
//Create a Java program for fixed deposit.
//Take deposit amount and interest rate.
//Calculate yearly interest amount.
//Display interest earned.

package com.alex.basics;
import java.util.Scanner;

public class FixedDeposit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Deposit Amount: ");
		double depositAmt = sc.nextDouble();
		
		System.out.println("Enter Interest Rate: ");
		float rate = sc.nextFloat();
		
		double yearlyInterestAmt = depositAmt * (rate/100);
		
		System.out.println("Display Interest Earned: " +yearlyInterestAmt);
		
		sc.close();
		
		
	}
	
}
