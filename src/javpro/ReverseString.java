package javpro;

import java.util.Arrays;
import java.util.Iterator;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "vishalgholap";
		String rev = "";
		String rev1 = "";
System.out.println(name);
		for (int i = name.length() - 1; i >= 0; i--) {

			rev = rev + name.charAt(i);
		}
		System.out.println(rev);

//		Another way
		System.out.println(name);
		char a[] = name.toCharArray();
		for (int i = a.length - 1; i >= 0; i--) {

			rev1 = rev1 + a[i];
		}
		System.out.println(rev1);
		
//		Another way 
		StringBuffer name1 = new StringBuffer("vishalgholap");
	System.out.println(	name1.reverse());
	
//	Another way
	StringBuilder name2 = new StringBuilder("vishalgholap");
	System.out.println(name2.reverse());
		
		
	}

}
