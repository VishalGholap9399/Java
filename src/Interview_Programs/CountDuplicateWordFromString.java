package Interview_Programs;

import java.util.HashSet;
import java.util.Set;

public class CountDuplicateWordFromString {

	public static void main(String[] args) {

		String a = "my name is vishal and my name is given by my dad";
		String[] a1 = a.split(" ");
		int count = 0;
		Set<String> s = new HashSet<>();
		for (String x : a1) {
			s.add(x);
		}

		for (String words : s) {
			count = 0;
			for (int i = 0; i < a1.length; i++) {
				String b = a1[i];
				if (words.equals(b)) {
					count++;
				}
			}
			if (count >= 2) {
				System.out.println(
						"The Duplicate Words from given String are : " + words + " and the count is : " + count);
			}

		}

	}

}
