package Interview_Programs;

public class CountVowels {

	public static void main(String[] args) {

		String a = "are you all educated in ";
		int count = 0;
		for (int i = 0; i < a.length(); i++) {
			char ch = a.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;
				System.out.println("the vowel found : " + ch);
			}

		}
		System.out.println("the count of vowels are :" + count);
	}

}
