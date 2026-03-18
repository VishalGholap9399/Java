package javpro;

public class CreatingConstrctor {
	String name;
	int age =25;

	public CreatingConstrctor() {
		this("sagar",27);
		System.out.println("this is my defoult constractor");

	}

	public CreatingConstrctor(String name) {
		
		this.name= "ajit";
		System.out.println("this is my Secound constractor"+ name);
	}
	public CreatingConstrctor(String name,int age) {
		 this.name= "ajit";
		System.out.println("this is my third constractor"+ name  +" and age "+age);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CreatingConstrctor c1 = new CreatingConstrctor();
		CreatingConstrctor c2 = new CreatingConstrctor("Vishal");
		CreatingConstrctor c3 = new CreatingConstrctor("ajit",25);
	}

}
