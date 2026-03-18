package Interview_Programs;

import java.util.HashSet;
import java.util.Set;

public class DuplicatesValueFromStringArray {

	public static void main(String[] args) {
		
		String[]a= {"ram","sham","narayan","sham","ram"};
		
		Set<String>s=new HashSet<>();
		for(String x:a) {
			s.add(x);
		}
		
		for(String x:s) {
			int count=0;
			for(int i=0;i<a.length;i++) {
				String b=a[i];
				if(x==b) {
					count++;
				}
			}
			if(count>=2) {
				System.out.println("Duplicate value from string array is : "+x+" and count is : "+count );
			}
		}
		
		
		
	}

}
