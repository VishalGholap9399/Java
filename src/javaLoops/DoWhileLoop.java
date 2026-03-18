package javaLoops;

import java.util.Scanner;

public class DoWhileLoop {
	public static void main(String[] args) {

		int i = 11;
		do {
			System.out.println("The value inside i is :" + i);
			i++;
		} while (i <= 10);

//		Another Example
		int YourNumber = 0;
		Scanner scanner = new Scanner(System.in);
		do {
			System.out.println("Enter the mistory Number :");
			YourNumber = scanner.nextInt();

		} while (YourNumber != 9);
		System.out.println("Yes the mistory Number is 9");

//		Another Example
		int num = 2;
		do {
			System.out.println(num);
			num += 2;
		} while (num <= 10);
	}
}
