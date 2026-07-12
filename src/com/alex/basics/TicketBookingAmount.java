//11. Reservation – Ticket Booking Amount
//Write a Java program for ticket booking.
//Take number of tickets and price per ticket.
//Calculate total booking amount.
//Display the total cost.

package com.alex.basics;
import java.util.Scanner;

public class TicketBookingAmount {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number of Tickets: ");
		int tickets = sc.nextInt();
		
		System.out.println("Enter the price per ticket: ");
		double price = sc.nextDouble();
		
		double total = tickets * price;
		
		System.out.println("The total booking amount is: " +total);
		
		sc.close();
		
		
	}
	
}
