package javaBasics;

public class StaticKeywords {

	public String name;
	
	public void ogname(String name) {
		System.out.println(name);
//		System.out.println("name is vishal");
	}
	// static method can directly called
	public static void age() {
		System.out.println("age is 25");
		
	}
	public static void main(String[] args) {
		
		//for non stsic calss we need to creat an object of that class
		StaticKeywords myName= new StaticKeywords();
		
		
		String MYOGN = myName.name = "vishal";
		myName.ogname(MYOGN);
		age();

	}

}
