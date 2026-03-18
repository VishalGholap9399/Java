package Interview_Programs;

public class CountNumbersOfWordsInString {

	public static void main(String[] args) {
		String a ="my name is vishal";
		String[] b=a.split(" ");
		int count=0;
		
		for(int i=0;i<b.length;i++) {
			count++;
		}
		System.out.println("The count of words in String are : "+count);
		
		
	}

}
