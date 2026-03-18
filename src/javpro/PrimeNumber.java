package javpro;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 7;
		int count = 0;

		if (num <= 2) {
			System.out.println("There no prime mnumber less than 2 ");
		}
		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0) {
				count++;
			}

		}
		if (count > 0) {
			System.out.println("This is not prime number");

		} else {
			System.out.println("This is prime Number");
		}
		System.out.println("Another Example");
		if (num < 1) {
			System.out.println("This is not prime number");
		}
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}
			if (count == 2) {
				System.out.println("This is an Prime Number ");
			} else {
				System.out.println("This is not prime number");
			}
		

	}

}
