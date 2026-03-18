package Interview_Programs;

import java.util.HashSet;
import java.util.Set;

public class DuplicatesWordFromString {

	public static void main(String[] args) {
		
		String a="my name is vishal and may name is given by my dad";
		String[] a1=a.split(" ");
		
		Set<String>s= new HashSet<>();
		Set<String>sd= new HashSet<>();
		
		for(String x:a1) {
			if(!s.add(x)) {
				sd.add(x);
			}
		}
		for(String x:sd) {
			System.out.println("The Duplicate Words from given String are : "+x);
		}
		
		

	}

}
