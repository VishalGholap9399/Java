package Interview_Programs;

public class FindOddAndEven {

	public static void main(String[] args) {

		
//	Type 1
		int num = 11;
		if (num > 0) {

			if (num % 2 == 0) {
				System.out.println(num + " :the number is Even");
			} else if (num % 2 == 1) {
				System.out.println(num + " :the number is Odd");
			}
		} else {
			System.out.println("Invalide Number");
		}
//	Type 2
		for (int i = 0; i <= 10; i++) {
			if (i > 0 && i > 1) {

				if (i % 2 == 0) {
					System.out.println(i + " :the number is Even");
				} else if (i % 2 == 1) {
					System.out.println(i + " :the number is Odd");
				}
			}else {
				System.out.println("Number is 0 or 1");
			}
		}

	}

}
