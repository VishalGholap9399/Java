package javaLoops;

public class WhileLoop {
	public static void main(String[] args) {
		int value = 1;
		while (value < 18) {
			System.out.println(value);
			value = value + 1;
		}
		System.out.println("first end here");
//		Another Example
		int i = 1;
		while (i <= 10) {
			System.out.println(i);
			i++;
		}
		System.out.println("secound end here");
//		Another Example
		int j = 10;
		System.out.println("the real value of j is :" + j);
		while (j > 0) {
			System.out.println("the value in j is : " + j);
			j--;
		}
		System.out.println("third end here");
//		Another Example
		int num = 2;
		while (num < 11) {
			System.out.println(num);
			num += 2;
		}

	}

}
