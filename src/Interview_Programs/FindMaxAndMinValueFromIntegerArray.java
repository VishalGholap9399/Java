package Interview_Programs;

public class FindMaxAndMinValueFromIntegerArray {

	public static void main(String[] args) {
		int[] a = { 2, 5, 1, 6, 9, 3 };
		int max = a[0];
		int min = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}
		System.out.println("The maximum value from given array is : " + max);

		for (int i = 0; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
			}
		}
		System.out.println("The maximum value from given array is : " + min);

	}

}
