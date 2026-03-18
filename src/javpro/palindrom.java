package javpro;

public class palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name ="eevee";
		String rev ="";
		char a[] = name.toCharArray();
		for(int i=a.length-1;i>=0;i--) {
			rev=rev+a[i];
		}
		if(rev.equals(name)) {
			System.out.println(name+" Given String is Paliandrom "+rev);
		}
		else {
			System.out.println("the string is not palindrom");
		}
		
		int num =101;
		String b = String.valueOf(num);
		System.out.println(b);
	String rev1="";
	for(int i=b.length()-1;i>=0;i--) {
		
			rev1=rev1+b.charAt(i);
	}
	if(b.equals(rev1)) {
		System.out.println("the number is paldrom  "+rev1);
	}else {
		System.out.println("the number is not palindrom");
	}

}
}
