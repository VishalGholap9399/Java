package javaLoops;

import java.util.Scanner;

public class javaForEach {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] Name = { "vishal", "dilip", "ajit" };

		for (int i = 0; i < Name.length; i++) {
			System.out.println(Name[i]);
		}

		int[] num = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 10 };

		for (int i = 0; i < num.length; i++) {
			if (num[i] % 2 == 0) {
				System.out.println(num[i] + " is even");
			}

			if (num[i] % 2 == 1) {
				System.out.println(num[i] + " is odd");
			}
		}
//			Another Example
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your Number :  ");
		int number = scanner.nextInt();

		if (number % 2 == 0) {
			System.out.println("the number is even");
		}
		else if(number % 2 == 1) {
			System.out.println("the nuber is odd ");
		}
		

	}

}
