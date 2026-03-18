package Interview_Programs;

public class Armstrong_Number {

	public static void main(String[] args) {
		
		//153,370,371,407
		int num = 153;
		int ognum = num;
		int sum = 0;

		while (num > 0) {
			sum = sum + (num % 10) * (num % 10) * (num % 10);
			num = num / 10;
		}

		if (sum == ognum) {
			System.out.println(ognum + " : Armstrong Number");
		} else {
			System.out.println(ognum + " : Not a Armstrong Number");

		}
	}

}
