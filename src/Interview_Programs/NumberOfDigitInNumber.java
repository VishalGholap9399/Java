package Interview_Programs;

public class NumberOfDigitInNumber {

	public static void main(String[] args) {

		int num=1234567;
		int count=0;
		while(num>0) {
			num=num/10;
			count++;
		}
		System.out.println("The count of Digits from given number is : "+count);
	}

}
