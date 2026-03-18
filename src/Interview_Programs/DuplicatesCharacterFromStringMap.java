package Interview_Programs;

import java.util.HashMap;
import java.util.Map;

public class DuplicatesCharacterFromStringMap {

	public static void main(String[] args) {

		String name = "vishal Dilip Gholap";

		Map<Character, Integer> s = new HashMap<>();

		for (char x : name.toCharArray()) {
			s.put(x, s.getOrDefault(x, 0) + 1);
		}
		for (Map.Entry<Character, Integer> entry : s.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

	}

}
