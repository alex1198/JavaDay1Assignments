//15. Insurance – Claim Amount
//Write a Java program to calculate claim amount.
//Take insured amount and claim percentage.
//Calculate claim value.
//Display the claim amount.

package com.alex.basics;
import java.util.Scanner;

public class ClaimAmount {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the insured Amount: ");
		double insuredAmt = sc.nextDouble();
		
		System.out.println("Enter the claim percentage: ");
		float claimPercentage = sc.nextFloat();
		
		double claimVal = insuredAmt * (claimPercentage/100);
		
		System.out.println("Claim Amount is: " +claimVal);
		
		sc.close();
		
	}
	
}
