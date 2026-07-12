//13. Banking – Loan EMI Calculation (Basic)
//Write a Java program for loan EMI calculation.
//Take loan amount and number of months.
//Divide loan amount equally per month.
//Display monthly EMI amount.

package com.alex.basics;
import java.util.Scanner;


public class LoanEMI {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Loan Amount: ");
		double loanAmount = sc.nextDouble();
		
		System.out.println("Enter the number of months: ");
		int numMonths = sc.nextInt();
		
		double monthlyLoan = loanAmount / numMonths;
		
		System.out.println("Monthly EMI Amount: " +monthlyLoan);
		
		sc.close();
		
		
	}
	
	
}
