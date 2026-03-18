package javpro;

public class FibonachiSeries {

	public static void main(String[] args) {
		
		int num1 =0, num2 =1, num3, number =10;
		System.out.println(num1 +"\n"+ num2);
		
		for (int i = 2; i <=number; i++) {
			num3 = num1+num2;
			System.out.println(num3);
			num1=num2;
			num2=num3;
			
		}
	}

}
