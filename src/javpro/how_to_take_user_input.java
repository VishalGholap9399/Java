package javpro;

import java.util.Scanner;

public class how_to_take_user_input {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter My Birth date : ");
		String userInput = scanner.nextLine();
		System.out.println("you Entered :" + userInput);

		if (userInput.equalsIgnoreCase("9 march")) {

			System.out.println("This is Your Birthdate");
			}
		else {
			System.out.println("Wrong Birth date ");
		}

	}
}
