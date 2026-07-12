//10. Finance – Monthly Salary Calculation
//Create a Java program for salary calculation.
//Take basic salary as input.
//Add allowance and subtract tax.
//Display the final monthly salary.

package com.alex.basics;

public class MonthlySalary {

	public static void main(String[] args) {
		
		double salary = 50000;
		double allowance = 1000;
		double tax = 5;
		
		double finalSalary = (salary + allowance) - ( (salary + allowance) * (tax/100) );
		
		System.out.println("The final monthly salary is: " +finalSalary);
		
	}
	
}
