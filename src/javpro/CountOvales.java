package javpro;

public class CountOvales {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Vishal Dilip Gholap";
		int Count=0;
		for (int i = 0; i <= name.length() - 1; i++) {
			char a = name.charAt(i);
			if (a == 'i' || a == 'a' || a == 'e'||a=='o'||a=='u') {
				System.out.println("String contains ovales which is :"+a);
			} else {
				//System.out.println("String does not contains ovales");

			}
		}
		
		if(name.contains("i")) {
			System.out.println("Yes");
			Count++;
			
		}else {
			System.out.println("No");
		}
		System.out.println(Count);
		

	}

}
