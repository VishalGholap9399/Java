package PatternExamples;

public class PatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int rows = 4; // Number of rows in the pattern

//        Outer loop for rows
		for (int i = rows; i >= 1; i--) {
			// Inner loop for columns
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			// Move to the next line after printing each row
			System.out.println();
		}
//       int k=1;

		for (int a = 1; a <= rows; a++) {
			int k = 1;
			for (int b = 1; b <= a; b++) {
				System.out.print("*");
				k++;
			}
			System.out.println();

		}
		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			for (int k = rows - i; k > 0; k--) {
				System.out.print("*");
			}
			System.out.println();
		}

		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < rows - i - 1; j++) {
				System.out.print(" ");
			}
			for (int k = 0; k <= i; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
