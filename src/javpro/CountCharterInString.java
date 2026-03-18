package javpro;

public class CountCharterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String myInfo = "my name is vishal dilip gholap and i am 25 years old.i also like to known abut the indian ans world philosopy";
		int count = 0;
		char myChar = 'i';
		int infolength = myInfo.length();
		for (int i = 0; i < myInfo.length(); i++) {
			System.out.println(myInfo.charAt(i));
			char x = myInfo.charAt(i);
			if (x == myChar) {
				count += 1;
			}
		}
		System.out.println(count);
//		Another Program
		String Thestring = "aaaabbbbbbcbcbcbcbcb";
		char a = 'a';
		char b = 'b';
		char c = 'c';
		int counta = 0;
		int countb = 0;
		int countc = 0;
		for (int i = 0; i < Thestring.length(); i++) {
			char mychar1 = Thestring.charAt(i);
			if (mychar1 == a) {
				counta += 1;
			} else if (mychar1 == b) {
				countb += 1;

			} else if (mychar1 == c) {
				countc += 1;
			}

		}
		System.out.println("the count of a is " + counta);
		System.out.println("the count of b is " + countb);
		System.out.println("the count of c is " + countc);
	}

}
