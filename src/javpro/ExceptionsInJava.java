package javpro;

public class ExceptionsInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String	names[]  = {"visal","sagar","Vinayak"};
	try {
		System.out.println(names[3]);
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println(e.getMessage());
	}
	

	}

}
