//Create a Student class in Java.
//Take marks of 3 subjects as input.
//Calculate total and average marks.
//Display student marks, total, and average.

package com.alex.basics;

import java.util.Scanner;

public class StudentMarks {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double maths = scanner.nextDouble();
		double physics = scanner.nextDouble();
		double chemistry = scanner.nextDouble();
		
		double total = maths + physics + chemistry;
		
		double average = total / 3;
		
		System.out.println("The marks in maths is:" +maths);
		System.out.println("The marks in physics is:" +physics);
		System.out.println("The marks in chemistry is:" +chemistry);
		System.out.println("The total is:" +total);
		System.out.println("The average is:" +average);
		
		
		scanner.close();
		
	}

}
