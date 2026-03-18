package Interview_Programs;

import java.util.Arrays;

public class SortArrayIntoOddAndEven {

	public static void main(String[] args) {
		int[] s = { 1, 3, 4, 2, 5, 6, 8, 9, 7 };
		Arrays.sort(s);
		int[] result = new int[s.length];
		int left = 0;
		int right = s.length-1;

		for (int x : s) {
			if (x % 2 == 0) {
				result[left++] = x;
			} else {
				result[right--] = x;
			}
		}
		System.out.println(Arrays.toString(result));
	}

}
