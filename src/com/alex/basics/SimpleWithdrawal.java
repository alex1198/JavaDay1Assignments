//4. Banking – Simple Withdrawal
//Create a Java program for bank withdrawal.
//Take current balance and withdrawal amount.
//Subtract the withdrawal amount from balance.
//Display remaining balance after withdrawal.

package com.alex.basics;

public class SimpleWithdrawal {

	public static void main(String[] args) {
		
		double curr_balance = 58000;
		double withdrawal_amt = 2100;
		
		double rem_bal = curr_balance - withdrawal_amt;
		
		System.out.println("The remaining balance is: " +rem_bal);
		
	}
	
}
