package Interview_Programs;

public class ReplaceNumberWithLetter {

	public static void main(String[] args) {
		for(int i=0;i<=20;i++) {
		String numbers=	String.valueOf(i).replace("3", "vishal").replace("1", "gholap");
		System.out.println(numbers);
		}
		
	}

}
