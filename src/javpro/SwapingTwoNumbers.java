package javpro;

public class SwapingTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i=9; int j=3;
		 System.out.println("Before Swap");
		 System.out.println("i is :"+i);
		 System.out.println("j is :"+j);
		
		int k=i;
		 i=j;
		 j=k;
		 System.out.println("After Swap");
		 System.out.println("i is :"+i);
		 System.out.println("j is :"+j);
		 
		 System.out.println("Swap using two variable");
	int a=1;
	int b=2;
	System.out.println("the value in a is "+a +" and "+"the value inside b is "+b);
	a=a+b;
	b=a-b;
	a=a-b;
	System.out.println("After Swap using two variable");
	System.out.println("the value in a is "+a +" and "+"the value inside b is "+b);
	
	
	}

}
