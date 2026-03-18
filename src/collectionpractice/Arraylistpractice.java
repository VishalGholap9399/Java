package collectionpractice;

import java.util.ArrayList;

public class Arraylistpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(999);
		numbers.add(99);
		numbers.add(9);
		System.out.println(numbers.get(0));
		System.out.println("first loop");
		for (int i = 0; i < numbers.size(); i++) {
			
			System.out.println(numbers.get(i));
			
		}
		System.out.println("secound loop");
		for(Integer value: numbers) {
			System.out.println(value);
		}
		numbers.remove(0);
		System.out.println("array after removing fist index");
		for(Integer value: numbers) {
			System.out.println(value);
		}
		numbers.remove(numbers.size()-1);
		System.out.println("array after removing last index");
		for(Integer value: numbers) {
			System.out.println(value);
		}
	}

}
