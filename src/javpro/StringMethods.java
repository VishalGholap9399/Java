package javpro;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "vishal";
		String name1 ="Vishal";
		String father = " Dilip";
		String surname = "    Gholap";
		String welcomeText = "welcome to the String methods";
		String pani = "Aaaj blue hai pani pani pani ";
		String otp = "Your one time password is : 9022362232";
		System.out.println(name);
//length method
		
		int nameLength = name.length();
		System.out.println(nameLength);
		
//concatination method
		
		System.out.println(name+" "+father+" "+surname);
		System.out.println(name.concat(surname));
		
//trim method
		
		System.out.println(name.concat(surname));
		System.out.println(name+surname.trim());
		
		
//Charater at index method
		
			for(int i=0; i<name.length();i++) {
				System.out.println(name.charAt(i));
			}
			
//contains method
			
			System.out.println(name.contains("i"));
			System.out.println(name.contains("x"));
			
//equals and equalsIgnoreCase methods
			
			System.out.println(name.equals(name));
			System.out.println(name.equals(surname));
			System.out.println(name.equals(name1));
			System.out.println(name.equalsIgnoreCase(name1));
			
//	Replace Method
			
			System.out.println(welcomeText);
			System.out.println(welcomeText.replace('t', 'X'));
			System.out.println(pani);
			System.out.println(pani.replace("pani", "SANI"));
			
//	Sub-String Methods
			
			System.out.println(otp);
			System.out.println(otp.substring(28, 37));
			
//	TO upper and lowerCase method
			
			System.out.println(name.toUpperCase());
			System.out.println(name.toLowerCase());
			
	
//	Split Method
			
			System.out.println(otp.split(":")[0]);
			System.out.println(otp.split(":")[1]);
//			OR

			System.out.println(Arrays.toString(otp.split(":")));
			
//			Replace All
			String str= "This#string%contains^special*characters&.";   
			str = str.replaceAll("[^a-zA-Z0-9]", " ");  
			System.out.println(str);  
			String removeSpace =str.replace(" ", "");
			System.out.println(removeSpace);
			
			
	}

}
