package javpro;

import java.util.Iterator;

public class Array {
	public static void main(String[] args) {
	
		
		int[] MyArray = new int[5];
		MyArray[0]= 1;
		MyArray[1]= 2;
		MyArray[2]= 4;
		MyArray[3]= 5;
		MyArray[4]= 6;
		System.out.println(MyArray[1]);
		int[] array1 = {1,3,4,5,6,7,8,9};
		
		System.out.print(array1[2]);
		
//		array of strings
		for (int i = 0; i < MyArray.length; i++) {
			System.out.println(MyArray[i]);
		}
//		Array of Intgers
		String[] names = {"vishal","ajit","tai"};
		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}
		for(String name: names) {
			System.out.println(name);
		}
	
		
	}

}
