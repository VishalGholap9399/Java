package Interview_Programs;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int[] a = { 6, 2, 3, 1, 4, 5,7 };

//	Type 1
//		 Arrays.sort(a);
		System.out.println(Arrays.toString(a));

//	Type 2
		for (int i = 0; i < a.length-1; i++) {
			for (int j = 0; j < a.length-1-i; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}System.out.println(Arrays.toString(a));

	}

}
