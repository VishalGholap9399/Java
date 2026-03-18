package Interview_Programs;

import java.util.HashSet;
import java.util.Set;

public class DuplicatesIntegerFromArrayAndRemove {

	public static void main(String[] args) {
		
		int[]a= {1,2,3,4,3,2,3,4,5,6};

		Set<Integer>s= new HashSet<>();
		Set<Integer>sd= new HashSet<>();
		
		for(int x:a) {
			if(!s.add(x)) {
				sd.add(x);
			}
		}
		for(int x:sd) {
			System.out.println(x+" is duplicate in array");
		}
		
			System.out.println("the array after remove duplicates"+s);
		
	}

}
