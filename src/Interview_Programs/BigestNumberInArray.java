package Interview_Programs;

public class BigestNumberInArray {

	public static void main(String[] args) {
		
		int[] a= {11,13,11,17,20,14,19};
		int max=a[0];
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("The max number in array is : "+max);
	}

}
