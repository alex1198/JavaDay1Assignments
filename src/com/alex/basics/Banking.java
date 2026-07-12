// Write a Java program to perform basic arithmetic operations.
//Take two numbers as input from the user.
//Perform addition, subtraction, multiplication, and division.
//Display all results clearly on the console.

package com.alex.basics;

import java.util.Scanner;

public class Banking {
	
	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		
		int addition = a + b;
		int substraction  = a - b;
		int multiply = a * b;
		double division = a / b;
		
		System.out.println("The addition of A and B is:" +addition);
		System.out.println("The substraction of A and B is:" +substraction);
		System.out.println("The multiplication of A and B is:" +multiply);
		System.out.println("The division of A and B is:" +division);
		
		scanner.close();
	}

}
