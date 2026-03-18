package collectionpractice;

import java.util.HashMap;
import java.util.Map;

public class HashmapPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "one");
		map.put(2, "Two");
		map.put(3, "Three");
		map.put(4, "Four");
		map.put(5, "Five");

		System.out.println(map.get(3));

		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			int Key = entry.getKey();
			String value = entry.getValue();
			System.out.println(Key + " : " + value);
		}
//		Another way to itrret through map
		for (Integer key : map.keySet()) {
			String value = map.get(key);
			System.out.println(key + "." + value);
		}

	}

}
