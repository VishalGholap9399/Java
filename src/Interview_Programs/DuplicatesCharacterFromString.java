package Interview_Programs;

import java.util.HashSet;
import java.util.Set;

public class DuplicatesCharacterFromString {

	public static void main(String[] args) {

		String name1 = "world of new word";
		String name =name1.replaceAll(" ", "");
		Set<Character> s = new HashSet<>();

		for (char x : name.toCharArray()) {
			s.add(x);
		}

		for (char x : s) {
			char a = x;
			int count = 0;
			for (int i = 0; i < name.length(); i++) {
				char b = name.charAt(i);
				if (a == b) {
					count++;
				}
			}
			if (count >= 2) {
				System.out.println("The Duplicate character found :" + x + " And count is " + count);
			}

		}

	}

}
