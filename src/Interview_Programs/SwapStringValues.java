package Interview_Programs;

public class SwapStringValues {

	public static void main(String[] args) {
		String a1=new String("hello");
		String a = "Vishal";
		String b = "Gholap";
		System.out.println("Value before swaping :" + a + " and " + b);

		a = a + b;
		b = a.substring(0, a.length() - b.length());
		a = a.substring(b.length());

		System.out.println("Value after swaping :" + a + " and " + b);

	}

}
