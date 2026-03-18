package Interview_Programs;

public class PalindromString {

	public static void main(String[] args) {
		String name="madam";
		String ogname=name;
		String rev="";
		for(int i=0;i<name.length();i++) {
			rev=name.charAt(i)+rev;
		}
		
		if(rev.equalsIgnoreCase(ogname)) {
			System.out.println("The give String is palindrom");
		}else {
			System.out.println("The give String is Not a palindrom");
		}

	}

}
