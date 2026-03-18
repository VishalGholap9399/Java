package Interview_Programs;

public class PalindromNumberORreverseNumber {

	public static void main(String[] args) {

		int num = 121;
		int ognum = num;
		int rev = 0;

		while (num > 0) {
			rev = rev * 10 + (num % 10);
			num = num / 10;
		}

		if (rev == ognum) {
			System.out.println(ognum + " : the Number is palindrom");
		} else {
			System.out.println(ognum + " : Not a Number is palindrom");
		}

	}

}
