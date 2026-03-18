package Interview_Programs;

import java.util.Arrays;

public class RotateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 4, 5 };
		int rcount = 3;
		System.out.println("Array Before Rotation :" + Arrays.toString(arr));
		for (int i = 1; i <= rcount; i++) {
			Rotate(arr);
		}

		System.out.println("Array After Rotation :" + Arrays.toString(arr));

	}

	public static void Rotate(int[] arr) {

		int last = arr[arr.length - 1];

		for (int i = arr.length - 1; i > 0; i--) {
			arr[i] = arr[i - 1];
		}
		arr[0] = last;
	}
}
