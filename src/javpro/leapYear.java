package javpro;

import java.util.Scanner;

public class leapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create a Scanner object for user input
		Scanner scanner = new Scanner(System.in);

		// Prompt the user to enter a year
		System.out.print("Enter a year: ");

		// Read the user's input as an integer
		int year = scanner.nextInt();

		// Check if the entered year is a leap year
		boolean isLeapYear = isLeapYear(year);

		// Display the result
		if (isLeapYear) {
			System.out.println(year + " is a leap year.");
		} else {
			System.out.println(year + " is not a leap year.");
		}

		// Close the scanner
		scanner.close();
	}

	// Function to check if a year is a leap year
	public static boolean isLeapYear(int year) {
		if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
			return true;
		} else {
			return false;
		}
	}

}
