//12. Reservation – Train Ticket Details
//Create a class TrainTicket.
//Take passenger name, train name, and seat number.
//Store the details in variables.
//Display all booking information.

package com.alex.basics;
import java.util.Scanner;

public class TrainTicketDetails {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the passenger name: ");
		String name = sc.next();
		
		System.out.println("Enter the train name: ");
		String trainName = sc.next();
		
		System.out.println("Enter the seat number: ");
		int seatNum = sc.nextInt();
		
		
		System.out.println("Passenger Name: " +name);
		System.out.println("Train Name: " +trainName);
		System.out.println("Seat Number: " +seatNum);
		
		
	}
	
}
