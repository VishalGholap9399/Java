package javpro;

class person {
	String name;
	int age;
}

class car {
	String name;
	int age;

	void speak() {
		System.out.println("Hello");
	}
}

class myname {
	
	void sayMyName() {
		System.out.println("My Name Is Vishal Gholap");
	}
	
}

public class ClassesAndObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		person person1 = new person();
		person1.name = "Vishal";
		person1.age = 24;
		System.out.println(person1.age + person1.name);
		
		car carname = new car();
		carname.name = "BMW";
		System.out.println(carname.name);
		carname.speak();
		
		myname name = new myname();
		name.sayMyName();

	}

}
