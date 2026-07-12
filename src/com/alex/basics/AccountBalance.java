//3. Banking – Account Balance
//Write a Java program to represent a bank account.
//Take account holder name and initial balance.
//Add a deposit amount to the balance.
//Display the updated account balance.

package com.alex.basics;

public class AccountBalance {

	public static void main(String[] args) {
		
		
		String account_name = "Alex";
		double initial_bal = 50000;
		
		double deposit_amount = 10000;
		
		double updated_amt = initial_bal + deposit_amount;
		
		System.out.println("The updated account balance is: " +updated_amt);
		
		
		
	}
	
}
