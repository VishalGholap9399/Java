package Interview_Programs;

import java.util.jar.Attributes.Name;

public class ReverseString {

	public static void main(String[] args) {

		String name = "vishalgholap";
		String rev = "";
// 	Type 1
		/*
		 * for (int i = 0; i < name.length(); i++) { rev = name.charAt(i) + rev; }
		 * System.out.println(rev);
		 */
//	Type 2

		for (int i = name.length() - 1; i >= 0; i--) {
			rev = rev + name.charAt(i);
		}
		System.out.println(rev);

//	Type 3
		StringBuilder sb = new StringBuilder("vishal");
		String reverse = sb.reverse().toString();
		System.out.println(reverse);

//	Type 4
		StringBuffer sf = new StringBuffer("gholap");
		String revbuff = sf.reverse().toString();
		System.out.println(revbuff);
	}

}
