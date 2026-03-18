package Interview_Programs;

public class Swap2NumbersWithout3rdVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=1;
		int b=2;
		System.out.println("The value of a is :"+a+" and b  " +b );
		System.out.println("After Swapping");
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("The value of a is :"+a+" and b  " +b );

	}

}
