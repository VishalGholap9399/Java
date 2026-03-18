package Interview_Programs;

import java.util.Arrays;

public class CheckAnagramString {

	public static void main(String[] args) {

		String a = "listen";
		String b = "Silent";

		String Word1 = a.toLowerCase();
		String word2 = b.toLowerCase();

		char[] a1 = Word1.toCharArray();
		char[] b1 = word2.toCharArray();

		Arrays.sort(a1);
		Arrays.sort(b1);

		boolean flag = Arrays.equals(a1, b1);

		if (flag) {
			System.out.println("The given Strings Are Anagarm ");
		} else {
			System.out.println("The given Strings Are not Anagarm ");
		}
	}

}
