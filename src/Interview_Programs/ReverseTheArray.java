package Interview_Programs;

import java.util.Arrays;

public class ReverseTheArray {

	public static void main(String[] args) {

		String[]a= {"ram","sham","narayan"};
		String[] rev = new String[a.length] ;
		int j=0;
		for(int i=a.length-1;i>=0;i--) {
			rev[j]=a[i];
			j++;
		}
		System.out.println(Arrays.toString(rev));
		
	}

}
